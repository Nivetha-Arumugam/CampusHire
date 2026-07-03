package model;

import java.util.Date;

// Plain entity class - not a User, just data + behavior about a job posting
public class Job {

    private int jobId;
    private int companyId;
    private String title;
    private String description;
    private double minCgpa;
    private int maxBacklogs;
    private double packageOffered;
    private String location;
    private Date deadline;

    public Job(int jobId, int companyId, String title, String description,
               double minCgpa, int maxBacklogs, double packageOffered,
               String location, Date deadline) {
        this.jobId = jobId;
        this.companyId = companyId;
        this.title = title;
        this.description = description;
        this.minCgpa = minCgpa;
        this.maxBacklogs = maxBacklogs;
        this.packageOffered = packageOffered;
        this.location = location;
        this.deadline = deadline;
    }

    // Core eligibility logic - reused wherever we need to check if a student qualifies
    public boolean checkEligibility(Student student) {
        return student.isEligibleFor(this.minCgpa, this.maxBacklogs);
    }

    // ---- Getters and Setters ----

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getMinCgpa() {
        return minCgpa;
    }

    public void setMinCgpa(double minCgpa) {
        this.minCgpa = minCgpa;
    }

    public int getMaxBacklogs() {
        return maxBacklogs;
    }

    public void setMaxBacklogs(int maxBacklogs) {
        this.maxBacklogs = maxBacklogs;
    }

    public double getPackageOffered() {
        return packageOffered;
    }

    public void setPackageOffered(double packageOffered) {
        this.packageOffered = packageOffered;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }
}
