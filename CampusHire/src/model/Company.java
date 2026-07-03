package model;

// Company IS-A User -> Inheritance
public class Company extends User {

    private String description;
    private String website;
    private int addedBy;   // officer_id who created this company account

    public Company(int id, String name, String email, String password,
                    String description, String website, int addedBy) {
        super(id, name, email, password);
        this.description = description;
        this.website = website;
        this.addedBy = addedBy;
    }

    // Overriding the abstract method from User -> Polymorphism
    @Override
    public String getDashboard() {
        return "Company Dashboard: Post Jobs, View Applicants, View Shortlist";
    }

    // ---- Getters and Setters ----

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public int getAddedBy() {
        return addedBy;
    }

    public void setAddedBy(int addedBy) {
        this.addedBy = addedBy;
    }
}
