//package DAO;
//
//
//
//import org.example.Enrollment;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class EnrollmentDAOImpl implements EnrollmentDAO {
//    private Connection conn;
//
//    public EnrollmentDAOImpl(Connection conn) {
//        this.conn = conn;
//    }
//
//    @Override
//    public void addEnrollment(Enrollment enrollment) {
//        String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)";
//        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
//            pstmt.setInt(1, enrollment.getStudentId());
//            pstmt.setInt(2, enrollment.getCourseId());
//            pstmt.executeUpdate();
//            System.out.println("Enrollment added!");
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public List<Enrollment> getAllEnrollments() {
//        List<Enrollment> list = new ArrayList<>();
//        String sql = "SELECT * FROM enrollments";
//        try (Statement stmt = conn.createStatement();
//             ResultSet rs = stmt.executeQuery(sql)) {
//            while (rs.next()) {
//                list.add(new Enrollment(
//                        rs.getInt("id"),
//                        rs.getInt("student_id"),
//                        rs.getInt("course_id")));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
//
//    @Override
//    public void deleteEnrollment(int id) {
//        String sql = "DELETE FROM enrollments WHERE id = ?";
//        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
//            pstmt.setInt(1, id);
//            pstmt.executeUpdate();
//            System.out.println("Enrollment deleted!");
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}