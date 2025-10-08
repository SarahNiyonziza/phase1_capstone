package DAO;

import org.example.Enrollment;

import java.util.List;

public interface EnrollmentDAO {
    void addEnrollment(Enrollment enrollment);
    List<Enrollment> getAllEnrollments();

    List<Enrollment> getAllEnrollment();

    void deleteEnrollment(int id);
}