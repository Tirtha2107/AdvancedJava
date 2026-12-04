import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CallableDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Radha@2107";

        try (Connection con = DriverManager.getConnection(url, user, password);
             CallableStatement cs = con.prepareCall("{CALL getStudent()}");
             ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " + rs.getString(2)
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
