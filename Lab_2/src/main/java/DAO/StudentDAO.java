
    package DAO;



import org.example.Student;

import java.util.List;

    public interface StudentDAO {
        void addStudent(Student student);
        List<Student> getAllStudents();
        void updateStudent(Student student);
        void deleteStudent(int id);
    }

