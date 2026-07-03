package dao;

import model.PlacementOfficer;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlacementOfficerDAO implements DAO<PlacementOfficer> {

    // ---- CREATE ----
    @Override
    public boolean insert(PlacementOfficer officer) {
        String sql = "INSERT INTO placement_officer (name, email, password) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, officer.getName());
            ps.setString(2, officer.getEmail());
            ps.setString(3, officer.getPassword());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---- READ (single officer by ID) ----
    @Override
    public PlacementOfficer getById(int id) {
        String sql = "SELECT * FROM placement_officer WHERE officer_id = ?";
        PlacementOfficer officer = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                officer = mapRowToOfficer(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return officer;
    }

    // ---- READ (used for login) ----
    public PlacementOfficer getByEmail(String email) {
        String sql = "SELECT * FROM placement_officer WHERE email = ?";
        PlacementOfficer officer = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                officer = mapRowToOfficer(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return officer;
    }

    // ---- READ (all officers) ----
    @Override
    public List<PlacementOfficer> getAll() {
        String sql = "SELECT * FROM placement_officer";
        List<PlacementOfficer> officers = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                officers.add(mapRowToOfficer(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return officers;
    }

    // ---- UPDATE ----
    @Override
    public boolean update(PlacementOfficer officer) {
        String sql = "UPDATE placement_officer SET name=?, email=?, password=? WHERE officer_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, officer.getName());
            ps.setString(2, officer.getEmail());
            ps.setString(3, officer.getPassword());
            ps.setInt(4, officer.getId());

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
        String sql = "DELETE FROM placement_officer WHERE officer_id = ?";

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
    private PlacementOfficer mapRowToOfficer(ResultSet rs) throws SQLException {
        return new PlacementOfficer(
                rs.getInt("officer_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password")
        );
    }
}
