package org.example;

import java.sql.*;

public class Course {
    private final String url = "jdbc:postgresql://localhost:5432/UniversityStudents";
    private final String user = "postgres";
    private final String pass = "123";
    public void listCourses(Connection conn) {
        try {
           // String sql = "SELECT * FROM courses";
            String sql = "SELECT course_id, course_name, credit FROM courses";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("See the available Courses:");
            while (rs.next()) {
                int Student_id = rs.getInt("course_id");
                String Student_name = rs.getString("course_name");

                int credit = rs.getInt("credit");


                System.out.println(Student_id + " | " + Student_name + " | " + " | " + credit);
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }}