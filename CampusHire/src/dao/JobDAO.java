package dao;

import model.Job;
import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JobDAO implements DAO<Job> {

    // ---- CREATE ----
    @Override
    public boolean insert(Job job) {
        String sql = "INSERT INTO job (company_id, title, description, min_cgpa, max_backlogs, " +
                     "package_offered, location, deadline) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, job.getCompanyId());
            ps.setString(2, job.getTitle());
            ps.setString(3, job.getDescription());
            ps.setDouble(4, job.getMinCgpa());
            ps.setInt(5, job.getMaxBacklogs());
            ps.setDouble(6, job.getPackageOffered());
            ps.setString(7, job.getLocation());
            ps.setDate(8, new Date(job.getDeadline().getTime()));   // java.util.Date -> java.sql.Date

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---- READ (single job by ID) ----
    @Override
    public Job getById(int id) {
        String sql = "SELECT * FROM job WHERE job_id = ?";
        Job job = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                job = mapRowToJob(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return job;
    }

    // ---- READ (all jobs - students browse this list) ----
    @Override
    public List<Job> getAll() {
        String sql = "SELECT * FROM job";
        List<Job> jobs = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                jobs.add(mapRowToJob(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    // ---- READ (all jobs posted by one company) ----
    public List<Job> getByCompanyId(int companyId) {
        String sql = "SELECT * FROM job WHERE company_id = ?";
        List<Job> jobs = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, companyId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                jobs.add(mapRowToJob(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    // ---- UPDATE ----
    @Override
    public boolean update(Job job) {
        String sql = "UPDATE job SET title=?, description=?, min_cgpa=?, max_backlogs=?, " +
                     "package_offered=?, location=?, deadline=? WHERE job_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getDescription());
            ps.setDouble(3, job.getMinCgpa());
            ps.setInt(4, job.getMaxBacklogs());
            ps.setDouble(5, job.getPackageOffered());
            ps.setString(6, job.getLocation());
            ps.setDate(7, new Date(job.getDeadline().getTime()));
            ps.setInt(8, job.getJobId());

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
        String sql = "DELETE FROM job WHERE job_id = ?";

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
    private Job mapRowToJob(ResultSet rs) throws SQLException {
        return new Job(
                rs.getInt("job_id"),
                rs.getInt("company_id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getDouble("min_cgpa"),
                rs.getInt("max_backlogs"),
                rs.getDouble("package_offered"),
                rs.getString("location"),
                rs.getDate("deadline")
        );
    }
}
