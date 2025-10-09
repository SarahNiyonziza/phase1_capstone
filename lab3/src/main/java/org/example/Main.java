package org.example;

import DAO.*;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Connection conn = databaseConnection.DatabaseConnection.getConnection();
        if (conn == null) {
            System.out.println("Cannot start app — DB not connected.");
            return;
        }

        StudentDAO studentDao = new StudentDAOImpl(conn);
        CourseDAO courseDao = new CourseDaoImpl(conn);
        EnrollmentDAO enrollmentDao = new EnrollmentDaoImpl(conn) {
        };


        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("UNIVERSITY MANAGEMENT ");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student in Course");
            System.out.println("4. View All Students");
            System.out.println("5. View All Courses");
            System.out.println("6. View All Enrollments");
            System.out.println("7. Delete Student");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    studentDao.addStudent(new Student(name, age));
                }
                case 2 -> {
                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();
                    courseDao.addCourse(new Course(cname));
                }
                case 3 -> {
                    System.out.print("Student ID: ");
                    int student_id = sc.nextInt();
                    System.out.print("Course ID: ");
                    int ccourse_id = sc.nextInt();
                    enrollmentDao.enrollStudent(new Enrollment(student_id, ccourse_id));
                }
                case 4 -> {
                    List<Student> students = studentDao.getAllStudents();
                    students.forEach(System.out::println);
                }
                case 5 -> {
                    List<Course> courses = courseDao.getAllCourses();
                    courses.forEach(System.out::println);
                }
                case 6 -> {
                    List<Enrollment> enrollments = enrollmentDao.getAllEnrollments();
                    enrollments.forEach(System.out::println);
                }
                case 7 -> {
                    System.out.print("Enter Student ID to delete: ");
                    int id = sc.nextInt();
                    studentDao.deleteStudent(id);
                }
                case 8 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println(" Invalid option!");
            }
        }
    }
}