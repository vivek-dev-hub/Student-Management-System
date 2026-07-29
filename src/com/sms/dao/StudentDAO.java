package com.sms.dao;

import com.sms.db.DatabaseConnection;
import com.sms.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // CREATE
    public boolean addStudent(Student s) throws SQLException {
        String sql = "INSERT INTO students (roll_number, first_name, last_name, email, phone, " +
                     "date_of_birth, gender, address, course, department, enrollment_year, gpa, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getRollNumber());
            ps.setString(2, s.getFirstName());
            ps.setString(3, s.getLastName());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getPhone());
            ps.setDate(6, s.getDateOfBirth());
            ps.setString(7, s.getGender());
            ps.setString(8, s.getAddress());
            ps.setString(9, s.getCourse());
            ps.setString(10, s.getDepartment());
            ps.setInt(11, s.getEnrollmentYear());
            ps.setDouble(12, s.getGpa());
            ps.setString(13, s.getStatus());

            return ps.executeUpdate() > 0;
        }
    }

    // READ ALL
    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        }
        return students;
    }

    // READ BY ID
    public Student getStudentById(int id) throws SQLException {
        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToStudent(rs);
        }
        return null;
    }

    // READ BY ROLL NUMBER
    public Student getStudentByRollNumber(String rollNumber) throws SQLException {
        String sql = "SELECT * FROM students WHERE roll_number = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, rollNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToStudent(rs);
        }
        return null;
    }

    // UPDATE
    public boolean updateStudent(Student s) throws SQLException {
        String sql = "UPDATE students SET first_name=?, last_name=?, email=?, phone=?, " +
                     "date_of_birth=?, gender=?, address=?, course=?, department=?, " +
                     "enrollment_year=?, gpa=?, status=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getPhone());
            ps.setDate(5, s.getDateOfBirth());
            ps.setString(6, s.getGender());
            ps.setString(7, s.getAddress());
            ps.setString(8, s.getCourse());
            ps.setString(9, s.getDepartment());
            ps.setInt(10, s.getEnrollmentYear());
            ps.setDouble(11, s.getGpa());
            ps.setString(12, s.getStatus());
            ps.setInt(13, s.getId());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // SEARCH BY NAME
    public List<Student> searchByName(String name) throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE LOWER(first_name) LIKE ? OR LOWER(last_name) LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + name.toLowerCase() + "%");
            ps.setString(2, "%" + name.toLowerCase() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) students.add(mapResultSetToStudent(rs));
        }
        return students;
    }

    // SEARCH BY COURSE
    public List<Student> searchByCourse(String course) throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE LOWER(course) LIKE ? OR LOWER(department) LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + course.toLowerCase() + "%");
            ps.setString(2, "%" + course.toLowerCase() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) students.add(mapResultSetToStudent(rs));
        }
        return students;
    }

    // FILTER BY STATUS
    public List<Student> filterByStatus(String status) throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE status = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) students.add(mapResultSetToStudent(rs));
        }
        return students;
    }

    // SEARCH BY ENROLLMENT YEAR
    public List<Student> filterByYear(int year) throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE enrollment_year = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, year);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) students.add(mapResultSetToStudent(rs));
        }
        return students;
    }

    // COUNT
    public int getTotalStudents() throws SQLException {
        String sql = "SELECT COUNT(*) FROM students";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    // HELPER
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setId(rs.getInt("id"));
        s.setRollNumber(rs.getString("roll_number"));
        s.setFirstName(rs.getString("first_name"));
        s.setLastName(rs.getString("last_name"));
        s.setEmail(rs.getString("email"));
        s.setPhone(rs.getString("phone"));
        s.setDateOfBirth(rs.getDate("date_of_birth"));
        s.setGender(rs.getString("gender"));
        s.setAddress(rs.getString("address"));
        s.setCourse(rs.getString("course"));
        s.setDepartment(rs.getString("department"));
        s.setEnrollmentYear(rs.getInt("enrollment_year"));
        s.setGpa(rs.getDouble("gpa"));
        s.setStatus(rs.getString("status"));
        return s;
    }
}
