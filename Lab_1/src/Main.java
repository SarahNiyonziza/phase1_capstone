import java.util.*;

public class Main {
    public static void main(String[] args) {

        EnrollmentService enrollmentService = new EnrollmentService();


        Instructor instructor1 = new Instructor("CS001", "Dr.Martin", "martin@gmail.com", "Information system");
        Instructor instructor2 = new Instructor("I002", "Dr.Kamana", "kamana@gmail.com", "Computer engineering");



        Course c1 = new Course("CS001", "java");
        Course c2 = new Course("I002", "Html");


        enrollmentService.assignInstructor("CS001", instructor1);
        enrollmentService.assignInstructor("I002", instructor2);


        c1.setInstructor(instructor1);
        c2.setInstructor(instructor2);

        Undergraduate u1 = new Undergraduate("U001", "Alice ", "alice@gmail.com", "java", 2);
        Undergraduate u2 = new Undergraduate("U002", "Ange", "ange@gmail.com", "Html", 3);
        Graduate grad1 = new Graduate("G001", "Karoli ", "karori@gmail.com", "MS Computer Science", "Dr.Martin");
        Graduate grad2 = new Graduate("G002", "Muhoza", "muhoza@gmail.com", "Ms Software development", "Dr.Kamana");

        u1.addGrade(3.5);
        u1.addGrade(3.8);

        grad1.addGrade(3.9);
        grad2.addGrade(3.7);


        enrollmentService.enrollStudent("CS001", u1);
        enrollmentService.enrollStudent("I002", u2);


        enrollmentService.enrollStudent("CS301", grad1);
        enrollmentService.enrollStudent("CS301", grad2);

        // Show course rosters
        enrollmentService.showDetailedRoster("CS101");
        enrollmentService.showDetailedRoster("CS201");
        enrollmentService.showDetailedRoster("CS301");

        enrollmentService.showAllCourseStats();

        List<Student> students = List.of(u1, u2, grad1, grad2);
        System.out.println("\nGPA Calculations (Polymorphism):");
        for (Student s : students) {
            System.out.println(s.getName() + " → GPA: " + String.format("%.2f", s.calculateGPA()));
        }
    }
}