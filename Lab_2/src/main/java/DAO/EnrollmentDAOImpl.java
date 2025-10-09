package DAO;

import org.example.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAOImpl implements EnrollmentDAO {
    private Connection conn;

    public EnrollmentDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addEnrollment(Enrollment enrollment) {
        String sql = "INSERT INTO enrollment (student_id, course_id) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, enrollment.getStudentId());
            pstmt.setInt(2, enrollment.getCourseId());
            pstmt.executeUpdate();
            System.out.println("Enrollment added!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Enrollment> getAllEnrollments() {
        return List.of();
    }

    @Override
    public List<Enrollment> getAllEnrollment() {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollment";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Enrollment(
                        rs.getInt("id"),
                        rs.getInt("student_id"),
                        rs.getInt("course_id")));





                    String sql1 = """
            SELECT e.id AS enrollment_id,
                   s.id AS student_id, s.name AS student_name, s.age AS student_age,
                   c.id AS course_id, c.course_name, c.credits
            FROM enrollments e
            JOIN students s ON e.student_id = s.id
            JOIN courses c ON e.course_id = c.id
            """;

                }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void deleteEnrollment(int id) {
        String sql = "DELETE FROM enrollment WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Enrollment deleted!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}