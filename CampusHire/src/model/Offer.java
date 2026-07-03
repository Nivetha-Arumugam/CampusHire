package model;

import java.util.Date;

// Represents the final offer letter issued once an application is marked "Selected"
public class Offer {

    private int offerId;
    private int applicationId;
    private String offerLetterText;
    private Date issuedDate;
    private String status;   // "Issued", "Accepted"

    public Offer(int offerId, int applicationId, Date issuedDate) {
        this.offerId = offerId;
        this.applicationId = applicationId;
        this.issuedDate = issuedDate;
        this.status = "Issued";   // default when created
    }

    // Generates a simple text-based offer letter.
    // Kept basic on purpose - this is plain string building, not a PDF library.
    public String generateLetter(String studentName, String jobTitle, double packageOffered) {
        this.offerLetterText =
                "Congratulations " + studentName + "!\n" +
                "You have been selected for the position of " + jobTitle + ".\n" +
                "Offered Package: " + packageOffered + " LPA\n" +
                "Issued Date: " + issuedDate;
        return this.offerLetterText;
    }

    // ---- Getters and Setters ----

    public int getOfferId() {
        return offerId;
    }

    public void setOfferId(int offerId) {
        this.offerId = offerId;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public String getOfferLetterText() {
        return offerLetterText;
    }

    public void setOfferLetterText(String offerLetterText) {
        this.offerLetterText = offerLetterText;
    }

    public Date getIssuedDate() {
        return issuedDate;
    }

    public void setIssuedDate(Date issuedDate) {
        this.issuedDate = issuedDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
