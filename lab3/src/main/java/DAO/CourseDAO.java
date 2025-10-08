package DAO;

import org.example.Course;
import java.util.List;

public interface CourseDAO {
    void addCourse(Course course);
    List<Course> getAllCourses();
}