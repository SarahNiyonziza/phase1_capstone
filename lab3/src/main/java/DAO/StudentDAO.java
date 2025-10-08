package DAO;

import org.example.Student;
import java.util.List;

public interface StudentDAO {
    void addStudent(Student student);
    List<Student> getAllStudents();
    void deleteStudent(int id);
}