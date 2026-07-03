package model;

// Student IS-A User -> Inheritance
public class Student extends User {

    private double cgpa;
    private String branch;
    private int backlogs;
    private String phone;
    private String resumeLink;

    public Student(int id, String name, String email, String password,
                    double cgpa, String branch, int backlogs, String phone, String resumeLink) {
        // calls User's constructor to set common fields
        super(id, name, email, password);
        this.cgpa = cgpa;
        this.branch = branch;
        this.backlogs = backlogs;
        this.phone = phone;
        this.resumeLink = resumeLink;
    }

    // Checks if this student meets a job's minimum requirements.
    // Used before allowing an application to be submitted.
    public boolean isEligibleFor(double minCgpa, int maxBacklogs) {
        return this.cgpa >= minCgpa && this.backlogs <= maxBacklogs;
    }

    // Overriding the abstract method from User -> Polymorphism
    @Override
    public String getDashboard() {
        return "Student Dashboard: View Jobs, My Applications, My Offers";
    }

    // ---- Getters and Setters ----

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public int getBacklogs() {
        return backlogs;
    }

    public void setBacklogs(int backlogs) {
        this.backlogs = backlogs;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getResumeLink() {
        return resumeLink;
    }

    public void setResumeLink(String resumeLink) {
        this.resumeLink = resumeLink;
    }
}
