import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Savepoint;

/**
 * Practice 5: Commit, rollback and savepoints.
 * Assumes an accounts table with id and balance columns.
 */
public class TransactionManagementExample {
    public static void transferFiveThousand(Connection conn) throws SQLException {
        conn.setAutoCommit(false);
        try {
            try (PreparedStatement debit = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance - 5000 WHERE id = 1");
                 PreparedStatement credit = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance + 5000 WHERE id = 2")) {
                debit.executeUpdate();
                credit.executeUpdate();
            }
            conn.commit();
            System.out.println("Transaction committed");
        } catch (SQLException e) {
            conn.rollback();
            System.out.println("Transaction rolled back");
            e.printStackTrace();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }

    public static void demonstrateSavepoint(Connection conn) throws SQLException {
        conn.setAutoCommit(false);
        Savepoint sp1 = null;
        try {
            // Perform initial operations here.
            sp1 = conn.setSavepoint("AfterDebit");

            // Perform more operations that may fail here.
            conn.commit();
        } catch (SQLException e) {
            if (sp1 != null) {
                conn.rollback(sp1); // Roll back only to the savepoint.
            } else {
                conn.rollback();
            }
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }
}
