package org.example;

public class Enrollment {
    private int id;
    private String studentName;
    private String courseName;
    private int studentId;
    private int courseId;

    // For inserting
    public Enrollment(int studentId, int courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    // For displaying
    public Enrollment(int id, String studentName, String courseName) {
        this.id = id;
        this.studentName = studentName;
        this.courseName = courseName;
    }

    public int getId() { return id; }
    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }

    @Override
    public String toString() {
        return "Enrollment " + id + ": " + studentName + " → " + courseName;
    }
}