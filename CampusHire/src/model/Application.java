package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Represents a student's application to a specific job.
// This is the "bridge" table between Student and Job.
public class Application {

    private int applicationId;
    private int studentId;
    private int jobId;
    private Date appliedDate;
    private String overallStatus;   // "In Progress", "Selected", "Rejected"

    // Each application can have multiple interview rounds
    private List<InterviewRound> rounds;

    public Application(int applicationId, int studentId, int jobId, Date appliedDate) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.jobId = jobId;
        this.appliedDate = appliedDate;
        this.overallStatus = "In Progress";   // default when first applied
        this.rounds = new ArrayList<>();
    }

    // Adds a new interview round to this application (e.g. Aptitude, Technical, HR)
    public void addRound(InterviewRound round) {
        rounds.add(round);
    }

    public void updateStatus(String newStatus) {
        this.overallStatus = newStatus;
    }

    // ---- Getters and Setters ----

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public Date getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(Date appliedDate) {
        this.appliedDate = appliedDate;
    }

    public String getOverallStatus() {
        return overallStatus;
    }

    public void setOverallStatus(String overallStatus) {
        this.overallStatus = overallStatus;
    }

    public List<InterviewRound> getRounds() {
        return rounds;
    }
}
