import java.sql.SQLException;

/**
 * Practice 4A: SQLException and chained exceptions.
 * Place your JDBC operations inside the try block.
 */
public class SQLExceptionHandlingExample {
    public static void handle() {
        try {
            // Write JDBC code here.
        } catch (SQLException e) {
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Message: " + e.getMessage());

            // Print chained exceptions
            while (e != null) {
                e.printStackTrace();
                e = e.getNextException();
            }
        }
    }
}
