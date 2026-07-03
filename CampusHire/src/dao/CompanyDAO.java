package dao;

import model.Company;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CompanyDAO implements DAO<Company> {

    // ---- CREATE ----
    @Override
    public boolean insert(Company company) {
        String sql = "INSERT INTO company (name, email, password, description, website, added_by) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, company.getName());
            ps.setString(2, company.getEmail());
            ps.setString(3, company.getPassword());
            ps.setString(4, company.getDescription());
            ps.setString(5, company.getWebsite());
            ps.setInt(6, company.getAddedBy());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---- READ (single company by ID) ----
    @Override
    public Company getById(int id) {
        String sql = "SELECT * FROM company WHERE company_id = ?";
        Company company = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                company = mapRowToCompany(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return company;
    }

    // ---- READ (used for login) ----
    public Company getByEmail(String email) {
        String sql = "SELECT * FROM company WHERE email = ?";
        Company company = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                company = mapRowToCompany(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return company;
    }

    // ---- READ (all companies) ----
    @Override
    public List<Company> getAll() {
        String sql = "SELECT * FROM company";
        List<Company> companies = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                companies.add(mapRowToCompany(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return companies;
    }

    // ---- UPDATE ----
    @Override
    public boolean update(Company company) {
        String sql = "UPDATE company SET name=?, email=?, password=?, description=?, website=? " +
                     "WHERE company_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, company.getName());
            ps.setString(2, company.getEmail());
            ps.setString(3, company.getPassword());
            ps.setString(4, company.getDescription());
            ps.setString(5, company.getWebsite());
            ps.setInt(6, company.getId());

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
        String sql = "DELETE FROM company WHERE company_id = ?";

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
    private Company mapRowToCompany(ResultSet rs) throws SQLException {
        return new Company(
                rs.getInt("company_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("description"),
                rs.getString("website"),
                rs.getInt("added_by")
        );
    }
}
