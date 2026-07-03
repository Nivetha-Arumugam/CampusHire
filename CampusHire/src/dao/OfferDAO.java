package dao;

import model.Offer;
import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OfferDAO implements DAO<Offer> {

    // ---- CREATE ----
    // Officer generates this once an application's overall_status becomes "Selected"
    @Override
    public boolean insert(Offer offer) {
        String sql = "INSERT INTO offer (application_id, offer_letter_text, issued_date, status) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, offer.getApplicationId());
            ps.setString(2, offer.getOfferLetterText());
            ps.setDate(3, new Date(offer.getIssuedDate().getTime()));
            ps.setString(4, offer.getStatus());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---- READ (single offer by ID) ----
    @Override
    public Offer getById(int id) {
        String sql = "SELECT * FROM offer WHERE offer_id = ?";
        Offer offer = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                offer = mapRowToOffer(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return offer;
    }

    // ---- READ (all offers) ----
    @Override
    public List<Offer> getAll() {
        String sql = "SELECT * FROM offer";
        List<Offer> offers = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                offers.add(mapRowToOffer(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return offers;
    }

    // ---- READ (offer for one specific application - "View My Offer" page) ----
    public Offer getByApplicationId(int applicationId) {
        String sql = "SELECT * FROM offer WHERE application_id = ?";
        Offer offer = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, applicationId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                offer = mapRowToOffer(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return offer;
    }

    // ---- UPDATE (e.g. status changes from "Issued" to "Accepted") ----
    @Override
    public boolean update(Offer offer) {
        String sql = "UPDATE offer SET status = ? WHERE offer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, offer.getStatus());
            ps.setInt(2, offer.getOfferId());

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
        String sql = "DELETE FROM offer WHERE offer_id = ?";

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
    private Offer mapRowToOffer(ResultSet rs) throws SQLException {
        Offer offer = new Offer(
                rs.getInt("offer_id"),
                rs.getInt("application_id"),
                rs.getDate("issued_date")
        );
        offer.setOfferLetterText(rs.getString("offer_letter_text"));
        offer.setStatus(rs.getString("status"));
        return offer;
    }
}
