import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Statement;

/**
 * Practice 4B: Reading and clearing non-fatal SQL warnings.
 */
public class SQLWarningExample {
    public static void displayWarnings(Statement stmt) throws SQLException {
        SQLWarning warning = stmt.getWarnings();
        while (warning != null) {
            System.out.println("Warning: " + warning.getMessage());
            warning = warning.getNextWarning();
        }
        stmt.clearWarnings();
    }
}
