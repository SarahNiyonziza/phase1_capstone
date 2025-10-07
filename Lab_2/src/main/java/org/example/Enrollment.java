import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class Enrollment {
    public Enrollment(int id, int studentId, int courseId) {
    }

    public static void updateEnrollment() {
    }

    public void updateEnrollment(Connection conn, int enrollmentId, int newCourseId) throws SQLException {
        String sql = "UPDATE enrollment SET course_id = ? WHERE enrollment_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, newCourseId);
        ps.setInt(2, enrollmentId);
        int rows = ps.executeUpdate();
        Enrollment.updateEnrollment();

        if (rows > 0) {
            System.out.println(" Enrollment updated successfully!");
        } else {
            System.out.println("No enrollment found with that ID.");
        }
    }

    public int getCourseId() {
        return getCourseId();
    }
}
    private int studentId;

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

void main() {
}


