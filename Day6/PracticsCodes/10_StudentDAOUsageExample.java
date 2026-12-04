import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

/**
 * Practice 6C: Example of using StudentDAO.
 * Replace the connection URL, username and password with your own database details.
 */
public class StudentDAOUsageExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/your_database";
        String user = "root";
        String pass = "your_password";

        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            StudentDAO dao = new StudentDAO(conn);
            dao.addStudent(new Student("David", "david@mail.com", 23, "Java", 92.5));
            List<Student> students = dao.getAllStudents();
            System.out.println("Total students: " + students.size());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
