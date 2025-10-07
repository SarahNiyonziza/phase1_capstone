package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/UniversityStudents";
        String username = "postgres";
        String password = "123";

        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            System.out.println("Connected to database");





                    Scanner sc = new Scanner(System.in);
                    students student = new students();
                    Course course = new Course();
                    Enrollements Enrollments = new Enrollements();

                    while (true) {
                        System.out.println(" UNIVERSITY SYSTEM");
                        System.out.println("1. Insert Student");
                        System.out.println("2. List Courses");
                        System.out.println("3. Update Enrollment");
                        System.out.println("4. Delete Student");
                        System.out.println("0. Exit");
                        System.out.print("Enter choice: ");
                        int choice = sc.nextInt();
                        sc.nextLine();
                        switch (choice) {

                            case 1: {
                                System.out.print("Enter student name: ");
                                String Student_name = sc.nextLine();
                                System.out.print("Enter student age: ");
                                int Student_age = Integer.parseInt(sc.nextLine());
                                System.out.print("Enter student_email: ");
                                String Student_email = sc.nextLine();
                                student.insertStudent(Student_name,Student_age,Student_email);

                            }break;
                            case 2:
                                course.listCourses(conn);
                                break;



                            case 3 : {
                                System.out.print("Enter student ID: ");
                                int sid = sc.nextInt();
                                System.out.print("Enter old course ID: ");
                                int oldId = sc.nextInt();
                                System.out.print("Enter new course ID: ");
                                int newId = sc.nextInt();

                                Enrollements.updateEnrollments();
                                System.out.println("Enrollement updated");
                            }break;
                            case 4 : {
                                System.out.print("Enter student ID to delete: ");
                                int id = sc.nextInt();
                                student.deleteStudent(id);
                            }break;
                            case 0 :{
                                System.out.println("go back");
                                System.exit(0);
                            }
                            default : System.out.println("Invalid choice.");
                        }
                    }
        }
        catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());

        }
            }

        }


