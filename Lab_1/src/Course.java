import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

/**
 * Course class - manages course information and enrolled students
 * Enhanced with Set to prevent duplicate enrollments
 */
class Course {
    private final String code;
    private final String title;
    private Instructor instructor;

    // LIST: Maintains order of enrollment
    private final List<Student> students;

    // SET: Ensures no duplicate students (stores student IDs)
    private final Set<String> enrolledStudentIds;

    public Course(String code, String title) {
        this.code = code;
        this.title = title;
        this.students = new ArrayList<>();
        this.enrolledStudentIds = new HashSet<>();
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    /**
     * Enroll student - uses Set to check for duplicates
     */
    public boolean enrollStudent(Student student) {
        // Check if student is already enrolled using Set
        if (enrolledStudentIds.contains(student.getId())) {
            System.out.println("Warning: " + student.getName() + " is already enrolled in " + code);
            return false;
        }

        // Add to both List (for order) and Set (for duplicate checking)
        students.add(student);
        enrolledStudentIds.add(student.getId());
        return true;
    }

    /**
     * Drop a student from the course
     */
    public boolean dropStudent(Student student) {
        if (enrolledStudentIds.remove(student.getId())) {
            students.remove(student);
            return true;
        }
        return false;
    }

    /**
     * Check if a student is enrolled
     */
    public boolean isEnrolled(String studentId) {
        return enrolledStudentIds.contains(studentId);
    }

    public List<Student> getStudents() {
        return students;
    }

    /**
     * Get number of enrolled students
     */
    public int getEnrollmentCount() {
        return students.size();
    }

    public void showRoster() {
        System.out.println("Course: " + title + " (" + code + ")");
        System.out.println("Instructor: " + (instructor != null ? instructor.getName() : "TBD"));
        System.out.println("Enrolled Students: " + students.size());
        for (Student s : students) {
            System.out.println(" - " + s.getName() + " (" + s.getLevel() + ")");
        }
    }

    @Override
    public String toString() {
        return "Course: " + code + " - " + title +
                ", Instructor: " + (instructor != null ? instructor.getName() : "TBD") +
                ", Students: " + students.size();
    }
}