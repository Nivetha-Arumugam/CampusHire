package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Single place that knows HOW to connect to the database.
// Every DAO class will call DBConnection.getConnection() instead of
// writing connection code over and over again.
public class DBConnection {

    // NOTE: port is 3307 because that's what this XAMPP install uses
    // (check C:\xampp1\mysql\bin\my.ini if this ever changes)
    private static final String URL = "jdbc:mysql://localhost:3307/campushire";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // default XAMPP password is empty

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        return conn;
    }

    // Quick manual test - run this file directly to check the connection works
    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("Connected to campushire database successfully!");
        } else {
            System.out.println("Connection failed.");
        }
    }
}
