package dao;

import model.Student;
import java.util.List;

// Quick manual test - NOT part of the final project, just for us to verify
// StudentDAO actually saves and reads data correctly before building more on top of it.
public class TestStudentDAO {

    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();

        // ---- Test 1: Insert a student ----
        // Note: id is 0 here because MySQL auto-generates it (AUTO_INCREMENT) - this value is ignored
        Student newStudent = new Student(
                0,
                "Nive",
                "nive@example.com",
                "password123",
                8.5,
                "CSE",
                0,
                "9876543210",
                "https://resume-link.com/nive"
        );

        boolean inserted = studentDAO.insert(newStudent);
        System.out.println("Insert successful? " + inserted);

        // ---- Test 2: Fetch all students ----
        List<Student> allStudents = studentDAO.getAll();
        System.out.println("\nAll students in database:");
        for (Student s : allStudents) {
            System.out.println(
                    s.getId() + " | " + s.getName() + " | " + s.getEmail() +
                    " | CGPA: " + s.getCgpa() + " | Branch: " + s.getBranch()
            );
        }

        // ---- Test 3: Fetch by email (used later for login) ----
        Student found = studentDAO.getByEmail("nive@example.com");
        if (found != null) {
            System.out.println("\nFound by email -> " + found.getName());
        } else {
            System.out.println("\nNo student found with that email.");
        }
    }
}
