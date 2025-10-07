package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class Enrollements {
    public static void updateEnrollments() {
    }

    public void updateEnrollment(Connection conn, int enrollmentId, int newCourseId) throws SQLException {
        String sql = "UPDATE enrollments SET course_id = ? WHERE enrollment_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, newCourseId);
        ps.setInt(2, enrollmentId);
        int rows = ps.executeUpdate();
        Enrollements.updateEnrollments();

        if (rows > 0) {
            System.out.println(" Enrollment updated successfully!");
        } else {
            System.out.println("No enrollment found with that ID.");
        }
    }}
