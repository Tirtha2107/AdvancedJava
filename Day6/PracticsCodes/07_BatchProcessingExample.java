import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Practice 6A: Insert multiple student records using JDBC batch processing.
 */
public class BatchProcessingExample {
    public static void insertStudents(Connection conn) throws SQLException {
        String sql = "INSERT INTO students (name, email, age) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "Alice");
            pstmt.setString(2, "alice@mail.com");
            pstmt.setInt(3, 20);
            pstmt.addBatch();

            pstmt.setString(1, "Bob");
            pstmt.setString(2, "bob@mail.com");
            pstmt.setInt(3, 22);
            pstmt.addBatch();

            pstmt.setString(1, "Charlie");
            pstmt.setString(2, "charlie@mail.com");
            pstmt.setInt(3, 21);
            pstmt.addBatch();

            int[] results = pstmt.executeBatch();
            System.out.println("Inserted " + results.length + " records");
        }
    }
}
