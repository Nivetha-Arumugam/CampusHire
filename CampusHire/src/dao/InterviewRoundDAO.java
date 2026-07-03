package dao;

import model.InterviewRound;
import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InterviewRoundDAO implements DAO<InterviewRound> {

    // ---- CREATE ----
    // Officer creates a new round (e.g. "Technical") once student clears the previous one
    @Override
    public boolean insert(InterviewRound round) {
        String sql = "INSERT INTO interview_round (application_id, round_name, round_status, round_date) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, round.getApplicationId());
            ps.setString(2, round.getRoundName());
            ps.setString(3, round.getRoundStatus());
            ps.setDate(4, new Date(round.getRoundDate().getTime()));

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---- READ (single round by ID) ----
    @Override
    public InterviewRound getById(int id) {
        String sql = "SELECT * FROM interview_round WHERE round_id = ?";
        InterviewRound round = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                round = mapRowToRound(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return round;
    }

    // ---- READ (all rounds) ----
    @Override
    public List<InterviewRound> getAll() {
        String sql = "SELECT * FROM interview_round";
        List<InterviewRound> rounds = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                rounds.add(mapRowToRound(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rounds;
    }

    // ---- READ (all rounds for one application - the most-used query here) ----
    // This is how you display "Aptitude: Cleared, Technical: Pending" for a student
    public List<InterviewRound> getByApplicationId(int applicationId) {
        String sql = "SELECT * FROM interview_round WHERE application_id = ?";
        List<InterviewRound> rounds = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, applicationId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                rounds.add(mapRowToRound(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rounds;
    }

    // ---- UPDATE (mark Cleared / Rejected) ----
    @Override
    public boolean update(InterviewRound round) {
        String sql = "UPDATE interview_round SET round_status = ? WHERE round_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, round.getRoundStatus());
            ps.setInt(2, round.getRoundId());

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
        String sql = "DELETE FROM interview_round WHERE round_id = ?";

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
    private InterviewRound mapRowToRound(ResultSet rs) throws SQLException {
        InterviewRound round = new InterviewRound(
                rs.getInt("round_id"),
                rs.getInt("application_id"),
                rs.getString("round_name"),
                rs.getDate("round_date")
        );
        round.setRoundStatus(rs.getString("round_status"));
        return round;
    }
}
