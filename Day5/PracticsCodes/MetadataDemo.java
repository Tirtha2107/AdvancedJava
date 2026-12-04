import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class MetadataDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Radha@2107";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {

            ResultSetMetaData md = rs.getMetaData();
            int columnCount = md.getColumnCount();

            System.out.println("Total Columns: " + columnCount);

            for (int i = 1; i <= columnCount; i++) {
                System.out.println(
                    "Column " + i + ": " + md.getColumnName(i) +
                    " | Type: " + md.getColumnTypeName(i)
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
