package dao;

import model.Application;
import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO implements DAO<Application> {

    // ---- CREATE ----
    // Called when a student applies to a job
    @Override
    public boolean insert(Application application) {
        String sql = "INSERT INTO application (student_id, job_id, applied_date, overall_status) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, application.getStudentId());
            ps.setInt(2, application.getJobId());
            ps.setDate(3, new Date(application.getAppliedDate().getTime()));
            ps.setString(4, application.getOverallStatus());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---- READ (single application by ID) ----
    // NOTE: this does NOT load its InterviewRounds - keeps it lightweight.
    // Use InterviewRoundDAO.getByApplicationId() separately when rounds are needed.
    @Override
    public Application getById(int id) {
        String sql = "SELECT * FROM application WHERE application_id = ?";
        Application application = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                application = mapRowToApplication(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return application;
    }

    // ---- READ (all applications) ----
    @Override
    public List<Application> getAll() {
        String sql = "SELECT * FROM application";
        List<Application> applications = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                applications.add(mapRowToApplication(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }

    // ---- READ (all applications by one student - "My Applications" page) ----
    public List<Application> getByStudentId(int studentId) {
        String sql = "SELECT * FROM application WHERE student_id = ?";
        List<Application> applications = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                applications.add(mapRowToApplication(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }

    // ---- READ (all applications for one job - company sees its applicants) ----
    public List<Application> getByJobId(int jobId) {
        String sql = "SELECT * FROM application WHERE job_id = ?";
        List<Application> applications = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                applications.add(mapRowToApplication(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }

    // ---- UPDATE (mainly used to change overall_status: Selected/Rejected) ----
    @Override
    public boolean update(Application application) {
        String sql = "UPDATE application SET overall_status = ? WHERE application_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, application.getOverallStatus());
            ps.setInt(2, application.getApplicationId());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---- DELETE ----
    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM application WHERE application_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---- Helper method ----
    private Application mapRowToApplication(ResultSet rs) throws SQLException {
        Application application = new Application(
                rs.getInt("application_id"),
                rs.getInt("student_id"),
                rs.getInt("job_id"),
                rs.getDate("applied_date")
        );
        application.setOverallStatus(rs.getString("overall_status"));
        return application;
    }
}
