import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Initialize Enrollment Service
        EnrollmentService enrollmentService = new EnrollmentService();

        // Instructors
        Instructor instructor1 = new Instructor("I001", "Dr. John Doe", "john@uni.edu", "Computer Science");
        Instructor instructor2 = new Instructor("I002", "Dr. Jane Smith", "jane@uni.edu", "Software Engineering");
        Instructor instructor3 = new Instructor("I003", "Dr. Bob Wilson", "bob@uni.edu", "Data Science");

        // Courses
        Course course1 = new Course("CS101", "Object-Oriented Programming");
        Course course2 = new Course("CS201", "Data Structures");
        Course course3 = new Course("CS301", "Algorithms");

        // Assign instructors
        enrollmentService.assignInstructor("CS101", instructor1);
        enrollmentService.assignInstructor("CS201", instructor2);
        enrollmentService.assignInstructor("CS301", instructor3);

        course1.setInstructor(instructor1);
        course2.setInstructor(instructor2);
        course3.setInstructor(instructor3);

        // Students
        Undergraduate undergrad1 = new Undergraduate("U001", "Alice Johnson", "alice@uni.edu", "Computer Science", 2);
        Undergraduate undergrad2 = new Undergraduate("U002", "Bob Smith", "bob@uni.edu", "Software Engineering", 3);
        Graduate grad1 = new Graduate("G001", "Diana Prince", "diana@uni.edu", "MS Computer Science", "Dr. John Doe");
        Graduate grad2 = new Graduate("G002", "Eve Martinez", "eve@uni.edu", "PhD Artificial Intelligence", "Dr. Jane Smith");

        // Add grades
        undergrad1.addGrade(3.5);
        undergrad1.addGrade(3.8);
        undergrad2.addGrade(3.4);
        grad1.addGrade(3.9);
        grad2.addGrade(3.7);

        // Enroll students
        enrollmentService.enrollStudent("CS101", undergrad1);
        enrollmentService.enrollStudent("CS101", undergrad2);
        enrollmentService.enrollStudent("CS101", grad1);

        enrollmentService.enrollStudent("CS201", undergrad1);
        enrollmentService.enrollStudent("CS201", grad2);

        enrollmentService.enrollStudent("CS301", grad1);
        enrollmentService.enrollStudent("CS301", grad2);

        // Show course rosters
        enrollmentService.showDetailedRoster("CS101");
        enrollmentService.showDetailedRoster("CS201");
        enrollmentService.showDetailedRoster("CS301");

        // Show instructor assignments
        enrollmentService.showAllCourseStats();

        // Demonstrate polymorphism
        List<Student> students = List.of(undergrad1, undergrad2, grad1, grad2);
        System.out.println("\nGPA Calculations (Polymorphism):");
        for (Student s : students) {
            System.out.println(s.getName() + " → GPA: " + String.format("%.2f", s.calculateGPA()));
        }
    }
}