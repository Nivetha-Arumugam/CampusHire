package server;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import dao.*;
import model.*;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.sql.Date;
import java.util.*;

public class MainServer {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // ---- Routes ----
        server.createContext("/login",       e -> handleLogin(e));
        server.createContext("/register",    e -> handleRegister(e));
        server.createContext("/jobs",        e -> handleJobs(e));
        server.createContext("/apply",       e -> handleApply(e));
        server.createContext("/addcompany",  e -> handleAddCompany(e));
        server.createContext("/postjob",     e -> handlePostJob(e));
        server.createContext("/applications",e -> handleApplications(e));

        server.setExecutor(null);
        server.start();
        System.out.println("CampusHire server started at http://localhost:8080");
    }

    // ==================== LOGIN ====================
    static void handleLogin(HttpExchange e) throws IOException {
        addCors(e);
        if (e.getRequestMethod().equalsIgnoreCase("OPTIONS")) { e.sendResponseHeaders(204, -1); return; }

        Map<String, String> p = parseBody(e);
        String email    = p.get("email");
        String password = p.get("password");
        String role     = p.get("role");  // "student", "company", "officer"

        boolean success = false;

        if ("student".equals(role)) {
            Student s = new StudentDAO().getByEmail(email);
            success = s != null && s.login(password);
        } else if ("company".equals(role)) {
            Company c = new CompanyDAO().getByEmail(email);
            success = c != null && c.login(password);
        } else if ("officer".equals(role)) {
            PlacementOfficer o = new PlacementOfficerDAO().getByEmail(email);
            success = o != null && o.login(password);
        }

        sendJson(e, success ? "{\"success\":true}" : "{\"success\":false}");
    }

    // ==================== REGISTER STUDENT ====================
    static void handleRegister(HttpExchange e) throws IOException {
        addCors(e);
        if (e.getRequestMethod().equalsIgnoreCase("OPTIONS")) { e.sendResponseHeaders(204, -1); return; }

        Map<String, String> p = parseBody(e);
        Student s = new Student(
            0,
            p.get("name"),
            p.get("email"),
            p.get("password"),
            Double.parseDouble(p.get("cgpa")),
            p.get("branch"),
            Integer.parseInt(p.get("backlogs")),
            p.get("phone"),
            p.getOrDefault("resumeLink", "")
        );

        boolean ok = new StudentDAO().insert(s);
        sendJson(e, ok ? "{\"success\":true}" : "{\"success\":false}");
    }

    // ==================== GET ALL JOBS ====================
    static void handleJobs(HttpExchange e) throws IOException {
        addCors(e);
        if (e.getRequestMethod().equalsIgnoreCase("OPTIONS")) { e.sendResponseHeaders(204, -1); return; }

        List<Job> jobs = new JobDAO().getAll();
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < jobs.size(); i++) {
            Job j = jobs.get(i);
            sb.append("{")
              .append("\"jobId\":").append(j.getJobId()).append(",")
              .append("\"title\":\"").append(j.getTitle()).append("\",")
              .append("\"location\":\"").append(j.getLocation()).append("\",")
              .append("\"packageOffered\":").append(j.getPackageOffered()).append(",")
              .append("\"minCgpa\":").append(j.getMinCgpa()).append(",")
              .append("\"maxBacklogs\":").append(j.getMaxBacklogs()).append(",")
              .append("\"companyId\":").append(j.getCompanyId())
              .append("}");
            if (i < jobs.size() - 1) sb.append(",");
        }
        sb.append("]");
        sendJson(e, sb.toString());
    }

    // ==================== APPLY TO JOB ====================
    static void handleApply(HttpExchange e) throws IOException {
        addCors(e);
        if (e.getRequestMethod().equalsIgnoreCase("OPTIONS")) { e.sendResponseHeaders(204, -1); return; }

        Map<String, String> p = parseBody(e);
        int studentId = Integer.parseInt(p.get("studentId"));
        int jobId     = Integer.parseInt(p.get("jobId"));

        // Check eligibility first
        Student student = new StudentDAO().getById(studentId);
        Job job         = new JobDAO().getById(jobId);

        if (student == null || job == null) {
            sendJson(e, "{\"success\":false,\"message\":\"Invalid student or job\"}");
            return;
        }

        if (!job.checkEligibility(student)) {
            sendJson(e, "{\"success\":false,\"message\":\"Not eligible for this job\"}");
            return;
        }

        Application app = new Application(0, studentId, jobId, new java.util.Date());
        boolean ok = new ApplicationDAO().insert(app);
        sendJson(e, ok ? "{\"success\":true}" : "{\"success\":false,\"message\":\"Already applied or error\"}");
    }

    // ==================== ADD COMPANY (officer) ====================
    static void handleAddCompany(HttpExchange e) throws IOException {
        addCors(e);
        if (e.getRequestMethod().equalsIgnoreCase("OPTIONS")) { e.sendResponseHeaders(204, -1); return; }

        Map<String, String> p = parseBody(e);
        Company c = new Company(
            0,
            p.get("name"),
            p.get("email"),
            p.get("password"),
            p.get("description"),
            p.get("website"),
            Integer.parseInt(p.get("officerId"))
        );

        boolean ok = new CompanyDAO().insert(c);
        sendJson(e, ok ? "{\"success\":true}" : "{\"success\":false}");
    }

    // ==================== POST JOB (company) ====================
    static void handlePostJob(HttpExchange e) throws IOException {
        addCors(e);
        if (e.getRequestMethod().equalsIgnoreCase("OPTIONS")) { e.sendResponseHeaders(204, -1); return; }

        Map<String, String> p = parseBody(e);
        Job j = new Job(
            0,
            Integer.parseInt(p.get("companyId")),
            p.get("title"),
            p.get("description"),
            Double.parseDouble(p.get("minCgpa")),
            Integer.parseInt(p.get("maxBacklogs")),
            Double.parseDouble(p.get("packageOffered")),
            p.get("location"),
            Date.valueOf(p.get("deadline"))   // expects "YYYY-MM-DD"
        );

        boolean ok = new JobDAO().insert(j);
        sendJson(e, ok ? "{\"success\":true}" : "{\"success\":false}");
    }

    // ==================== VIEW APPLICATIONS ====================
    static void handleApplications(HttpExchange e) throws IOException {
        addCors(e);
        if (e.getRequestMethod().equalsIgnoreCase("OPTIONS")) { e.sendResponseHeaders(204, -1); return; }

        String query = e.getRequestURI().getQuery();  // e.g. studentId=1
        Map<String, String> params = parseQuery(query);

        List<Application> apps;
        if (params.containsKey("studentId")) {
            apps = new ApplicationDAO().getByStudentId(Integer.parseInt(params.get("studentId")));
        } else if (params.containsKey("jobId")) {
            apps = new ApplicationDAO().getByJobId(Integer.parseInt(params.get("jobId")));
        } else {
            apps = new ApplicationDAO().getAll();
        }

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < apps.size(); i++) {
            Application a = apps.get(i);
            sb.append("{")
              .append("\"applicationId\":").append(a.getApplicationId()).append(",")
              .append("\"studentId\":").append(a.getStudentId()).append(",")
              .append("\"jobId\":").append(a.getJobId()).append(",")
              .append("\"status\":\"").append(a.getOverallStatus()).append("\"")
              .append("}");
            if (i < apps.size() - 1) sb.append(",");
        }
        sb.append("]");
        sendJson(e, sb.toString());
    }

    // ==================== HELPERS ====================

    // Parse POST body (form data: key=value&key=value)
    static Map<String, String> parseBody(HttpExchange e) throws IOException {
        InputStream is = e.getRequestBody();
        String body = new String(is.readAllBytes());
        return parseQuery(body);
    }

    static Map<String, String> parseQuery(String query) throws UnsupportedEncodingException {
        Map<String, String> map = new HashMap<>();
        if (query == null || query.isEmpty()) return map;
        for (String pair : query.split("&")) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2) {
                map.put(URLDecoder.decode(kv[0], "UTF-8"),
                        URLDecoder.decode(kv[1], "UTF-8"));
            }
        }
        return map;
    }

    // Send JSON response
    static void sendJson(HttpExchange e, String json) throws IOException {
        e.getResponseHeaders().set("Content-Type", "application/json");
        e.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        byte[] bytes = json.getBytes();
        e.sendResponseHeaders(200, bytes.length);
        e.getResponseBody().write(bytes);
        e.getResponseBody().close();
    }

    // Allow browser to call our server (CORS)
    static void addCors(HttpExchange e) {
        e.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        e.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        e.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
    }
}
