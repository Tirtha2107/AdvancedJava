import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ResultSetDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Radha@2107";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {

            while (rs.next()) {
                // Access values by column name and by column index.
                int id = rs.getInt("id");
                String name = rs.getString(2);
                int age = rs.getInt("age");
                String email = rs.getString(4);

                System.out.println(id + " | " + name + " | " + age + " | " + email);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
