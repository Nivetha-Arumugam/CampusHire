package model;

// PlacementOfficer IS-A User -> Inheritance
public class PlacementOfficer extends User {

    public PlacementOfficer(int id, String name, String email, String password) {
        super(id, name, email, password);
    }

    // Overriding the abstract method from User -> Polymorphism
    @Override
    public String getDashboard() {
        return "Officer Dashboard: Manage Companies, Track Applications, Issue Offers";
    }
}
