import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PreparedStatementInsertDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Radha@2107";
        String sql = "INSERT INTO students (id, name, age, email) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 4);
            ps.setString(2, "Sneha");
            ps.setInt(3, 20);
            ps.setString(4, "sneha@gmail.com");

            int rows = ps.executeUpdate();
            System.out.println(rows + " record(s) inserted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
