import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Practice 3: Updating, inserting and deleting rows using an updatable ResultSet.
 * The SELECT includes the primary key. Driver/table support is required.
 */
public class UpdatableResultSetExample {
    public static void demonstrate(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_UPDATABLE);
             ResultSet rs = stmt.executeQuery(
                     "SELECT id, name, marks FROM students")) {

            // Updating a row
            while (rs.next()) {
                if (rs.getInt("id") == 101) {
                    rs.updateDouble("marks", 95.5);
                    rs.updateRow();
                }
            }

            // Inserting a new row
            rs.moveToInsertRow();
            rs.updateString("name", "New Student");
            rs.updateDouble("marks", 88.0);
            rs.insertRow();
            rs.moveToCurrentRow();

            // Deleting the third row
            if (rs.absolute(3)) {
                rs.deleteRow();
            }
        }
    }
}
