import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;


class Course {
    private final String code;
    private final String title;
    private Instructor instructor;

    private final List<Student> students;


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


    public boolean enrollStudent(Student student) {

        if (enrolledStudentIds.contains(student.getId())) {
            System.out.println("Warning: " + student.getName() + " is already enrolled in " + code);
            return false;
        }


        students.add(student);
        enrolledStudentIds.add(student.getId());
        return true;
    }


    public boolean dropStudent(Student student) {
        if (enrolledStudentIds.remove(student.getId())) {
            students.remove(student);
            return true;
        }
        return false;
    }


    public boolean isEnrolled(String studentId) {
        return enrolledStudentIds.contains(studentId);
    }

    public List<Student> getStudents() {
        return students;
    }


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