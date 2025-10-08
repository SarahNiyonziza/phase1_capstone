package DAO;

import org.example.Enrollment;
import java.util.List;

public interface EnrollmentDAO {
    void enrollStudent(Enrollment enrollment);
    List<Enrollment> getAllEnrollments();
}