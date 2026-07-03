package dao;

import model.Student;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Implements DAO<Student> -> must provide insert, update, delete, getById, getAll
// This class is the ONLY place in the project that writes raw SQL for students.
// Everything else (servlets, login logic) calls these methods instead of
// writing SQL directly - this keeps SQL isolated in one layer.
public class StudentDAO implements DAO<Student> {

    // ---- CREATE ----
    @Override
    public boolean insert(Student student) {
        String sql = "INSERT INTO student (name, email, password, cgpa, branch, backlogs, phone, resume_link) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPassword());
            ps.setDouble(4, student.getCgpa());
            ps.setString(5, student.getBranch());
            ps.setInt(6, student.getBacklogs());
            ps.setString(7, student.getPhone());
            ps.setString(8, student.getResumeLink());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;   // true if insert succeeded

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---- READ (single student by ID) ----
    @Override
    public Student getById(int id) {
        String sql = "SELECT * FROM student WHERE student_id = ?";
        Student student = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                student = mapRowToStudent(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }

    // ---- READ (used for login - find student by email) ----
    public Student getByEmail(String email) {
        String sql = "SELECT * FROM student WHERE email = ?";
        Student student = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                student = mapRowToStudent(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }

    // ---- READ (all students) ----
    @Override
    public List<Student> getAll() {
        String sql = "SELECT * FROM student";
        List<Student> students = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    // ---- UPDATE ----
    @Override
    public boolean update(Student student) {
        String sql = "UPDATE student SET name=?, email=?, password=?, cgpa=?, branch=?, " +
                     "backlogs=?, phone=?, resume_link=? WHERE student_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPassword());
            ps.setDouble(4, student.getCgpa());
            ps.setString(5, student.getBranch());
            ps.setInt(6, student.getBacklogs());
            ps.setString(7, student.getPhone());
            ps.setString(8, student.getResumeLink());
            ps.setInt(9, student.getId());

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
        String sql = "DELETE FROM student WHERE student_id = ?";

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
    // Converts one row of the ResultSet into a Student object.
    // Pulled into its own method since getById, getByEmail, and getAll all need this.
    private Student mapRowToStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("student_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getDouble("cgpa"),
                rs.getString("branch"),
                rs.getInt("backlogs"),
                rs.getString("phone"),
                rs.getString("resume_link")
        );
    }
}
