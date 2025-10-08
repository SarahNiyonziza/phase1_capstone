package org.example;

import DAO.*;
import DatabaseConnection.DatabaseConnection;
import org.example.Course;
//import org.example.Enrollment;
import org.example.Student;

import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();

        if (conn != null) {

            StudentDAO studentDAO = new StudentDAOImpl(conn);
            CourseDAO courseDAO = new CourseDAOImpl(conn);
           EnrollmentDAO enrollmentDAO = new EnrollmentDAOImpl(conn);

            studentDAO.addStudent(new Student("sarah", 12));
            studentDAO.addStudent(new Student("mutoni", 21));

            courseDAO.addCourse(new Course("kinyarwanda"));
            courseDAO.addCourse(new Course("english"));

           enrollmentDAO.addEnrollment(new Enrollment(1, 1,1));
            enrollmentDAO.addEnrollment(new Enrollment(2, 2,2));


            System.out.println(" Courses:");
            for (Course c : courseDAO.getAllCourses()) {
                System.out.println(c.getId() + " - " + c.getCourseName());
            }

            System.out.println(" Students:");
            for (Student s : studentDAO.getAllStudents()) {
                System.out.println(s.getId() + " - " + s.getName() + " - " + s.getAge());
            }
            System.out.println(" Enrollments:");
           for (Enrollment e : enrollmentDAO.getAllEnrollments()) {
              System.out.println("Enrollment " + e.getId() +
                      ": Student " + e.getStudentId() +
                      " → Course " + e.getCourseId());
              Enrollment e1=new Enrollment(e.getId(),e.getStudentId(),e.getCourseId());
              enrollmentDAO.getAllEnrollments();
           }

            try { conn.close(); } catch (Exception ex) { ex.printStackTrace(); }
        } else {
            System.out.println(" Database connection failed!");
        }
    }
}