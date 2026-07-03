package model;

import java.util.Date;

// Represents one round (Aptitude, Technical, HR, etc.) within an Application.
// Separating this into its own class lets each application have a flexible
// number of rounds, instead of fixed columns like "aptitude_status", "hr_status".
public class InterviewRound {

    private int roundId;
    private int applicationId;
    private String roundName;     // e.g. "Aptitude", "Technical", "HR"
    private String roundStatus;   // "Pending", "Cleared", "Rejected"
    private Date roundDate;

    public InterviewRound(int roundId, int applicationId, String roundName, Date roundDate) {
        this.roundId = roundId;
        this.applicationId = applicationId;
        this.roundName = roundName;
        this.roundDate = roundDate;
        this.roundStatus = "Pending";   // default status
    }

    public void markCleared() {
        this.roundStatus = "Cleared";
    }

    public void markRejected() {
        this.roundStatus = "Rejected";
    }

    // ---- Getters and Setters ----

    public int getRoundId() {
        return roundId;
    }

    public void setRoundId(int roundId) {
        this.roundId = roundId;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public String getRoundName() {
        return roundName;
    }

    public void setRoundName(String roundName) {
        this.roundName = roundName;
    }

    public String getRoundStatus() {
        return roundStatus;
    }

    public void setRoundStatus(String roundStatus) {
        this.roundStatus = roundStatus;
    }

    public Date getRoundDate() {
        return roundDate;
    }

    public void setRoundDate(Date roundDate) {
        this.roundDate = roundDate;
    }
}
