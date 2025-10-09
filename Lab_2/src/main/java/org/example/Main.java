package org.example;

import DAO.*;
import DatabaseConnection.DatabaseConnection;
import org.example.Course;
import org.example.Enrollment;
import org.example.Student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();

        if (conn != null) {

            StudentDAO studentDAO = new StudentDAOImpl(conn);
            CourseDAO courseDAO = new CourseDAOImpl(conn);
           EnrollmentDAO enrollmentDAO = new EnrollmentDAOImpl(conn);

            studentDAO.addStudent(new Student("aline", 19));
            studentDAO.addStudent(new Student("lorisse", 30));

            courseDAO.addCourse(new Course("science"));
            courseDAO.addCourse(new Course("french"));


            System.out.println("all enrollement");


//           enrollmentDAO.addEnrollment(new Enrollment(1, 1,1));
//            enrollmentDAO.addEnrollment(new Enrollment(2, 2,2));



            for (Course c : courseDAO.getAllCourses()) {
                System.out.println(c.getId() + " - " + c.getCourseName());
            }

            System.out.println(" Students:");
            for (Student s : studentDAO.getAllStudents()) {
                System.out.println(s.getId() + " - " + s.getName() + " - " + s.getAge());
            }
            System.out.println(" Enrollments:");
            System.out.println("Enrollments:");
            List<Enrollment> enrollments = enrollmentDAO.getAllEnrollments();
            for (Enrollment e : enrollments) {
                System.out.println("Enrollment " + e.getId() +
                        ": Student " + e.getStudentId() +
                        " → Course " + e.getCourseId());
            }
            enrollmentDAO.addEnrollment(new Enrollment(1, 1, 1));
            enrollmentDAO.addEnrollment(new Enrollment(2, 2, 2));




            try { conn.close(); } catch (Exception ex) { ex.printStackTrace(); }
        } else {
            System.out.println(" Database connection failed!");
        }
    }
}