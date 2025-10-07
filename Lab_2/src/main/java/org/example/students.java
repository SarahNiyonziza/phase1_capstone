package org.example;

import java.sql.*;

public class students {
    private final String url = "jdbc:postgresql://localhost:5432/UniversityStudents";
    private final String user = "postgres";
    private final String pass = "123";

    public void insertStudent(String Student_name, int Student_age, String Student_email) {
        String sql = "INSERT INTO students (Student_name, Student_age, Student_email) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url,user,pass);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, Student_name);
            ps.setInt(2, Student_age);
            ps.setString(3, Student_email);
            ps.executeUpdate();

            System.out.println(" Student added successfully!");
        } catch (SQLException e) {
            System.out.println("Error inserting student: " + e.getMessage());
        }
    }

    public void deleteStudent(int student_id) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, student_id);
            int rows= ps.executeUpdate();

            if (rows> 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("No student found with that ID.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
}

