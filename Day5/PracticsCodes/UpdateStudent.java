import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateStudent {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "Radha@2107";
        String sql = "UPDATE students SET age = ? WHERE id = ?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 23);
            ps.setInt(2, 1);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record(s) updated successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
