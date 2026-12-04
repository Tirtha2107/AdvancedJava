import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Practice 2: executeQuery(), executeUpdate() and execute().
 * Pass an open Connection. The students table should exist.
 */
public class ExecutingQueriesAndUpdates {
    public static void demonstrate(Connection conn) throws SQLException {
        // SELECT query
        try (PreparedStatement pstmt =
                     conn.prepareStatement("SELECT * FROM students");
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getString(1));
            }
        }

        // INSERT / UPDATE / DELETE
        try (PreparedStatement pstmt =
                     conn.prepareStatement("UPDATE students SET age = ? WHERE id = ?")) {
            pstmt.setInt(1, 21);
            pstmt.setInt(2, 1);
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " row(s) affected");
        }

        // Generic execute
        try (Statement stmt = conn.createStatement()) {
            boolean isResultSet = stmt.execute("SELECT * FROM students");
            if (isResultSet) {
                try (ResultSet rs = stmt.getResultSet()) {
                    while (rs.next()) {
                        System.out.println(rs.getString(1));
                    }
                }
            } else {
                int count = stmt.getUpdateCount();
                System.out.println("Update count: " + count);
            }
        }
    }
}
