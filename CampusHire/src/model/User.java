package model;

// Abstract class - cannot be instantiated directly.
// Student, Company, and PlacementOfficer all extend this.
public abstract class User {

    protected int id;
    protected String name;
    protected String email;
    protected String password;

    public User(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Simple login check - compares entered password with stored one
    public boolean login(String enteredPassword) {
        return this.password.equals(enteredPassword);
    }

    // Abstract method - every subclass MUST implement its own version.
    // This is where Polymorphism comes in: each user type shows a different dashboard.
    public abstract String getDashboard();

    // ---- Getters and Setters (Encapsulation) ----

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
