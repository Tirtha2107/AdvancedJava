import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentDB {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        System.out.println("==================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        do {
            System.out.println("\n----------- MAIN MENU -----------");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete Student");
            System.out.println("6. Display Table Metadata");
            System.out.println("7. Exit");
            System.out.println("---------------------------------");

            System.out.print("Enter your choice: ");
            choice = readInt();

            try {
                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        viewStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 6:
                        displayMetadata();
                        break;

                    case 7:
                        System.out.println("Thank you for using the application!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }

        } while (choice != 7);

        sc.close();
    }

    // Read integer safely
    static int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // Read valid student name
    static String readName() {
        while (true) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Name cannot be empty!");
        }
    }

    // Read and validate email
    static String readEmail() {
        while (true) {
            System.out.print("Enter email: ");
            String email = sc.nextLine().trim();

            if (email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }

            System.out.println("Invalid email format!");
        }
    }

    // Read positive age
    static int readAge() {
        while (true) {
            System.out.print("Enter age: ");
            int age = readInt();

            if (age > 0) {
                return age;
            }

            System.out.println("Age must be greater than 0!");
        }
    }

    // Read course
    static String readCourse() {
        while (true) {
            System.out.print("Enter course: ");
            String course = sc.nextLine().trim();

            if (!course.isEmpty()) {
                return course;
            }

            System.out.println("Course cannot be empty!");
        }
    }

    // Read marks
    static double readMarks() {
        while (true) {
            System.out.print("Enter marks (0-100): ");

            try {
                double marks = Double.parseDouble(sc.nextLine());

                if (Double.isFinite(marks) && marks >= 0 && marks <= 100) {
                    return marks;
                }

            } catch (NumberFormatException e) {
                // Ask again
            }

            System.out.println("Enter valid marks between 0 and 100!");
        }
    }

    // 1. ADD STUDENT
    static void addStudent() throws SQLException {

        System.out.println("\n--- ADD NEW STUDENT ---");

        String name = readName();
        String email = readEmail();
        int age = readAge();
        String course = readCourse();
        double marks = readMarks();

        String sql = "INSERT INTO students(name, email, age, course, marks) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setString(4, course);
            ps.setDouble(5, marks);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
            }
        }
    }

    // 2. VIEW ALL STUDENTS
    static void viewStudents() throws SQLException {

        System.out.println("\n--- ALL STUDENTS ---");

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            displayTable(rs);
        }
    }

    // 3. SEARCH STUDENT
    static void searchStudent() throws SQLException {

        System.out.println("\n--- SEARCH STUDENT ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");

        System.out.print("Enter choice: ");
        int option = readInt();

        String sql;

        try (Connection con = DBConnection.getConnection()) {

            if (option == 1) {

                System.out.print("Enter student ID: ");
                int id = readInt();

                sql = "SELECT * FROM students WHERE id = ?";

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, id);

                    try (ResultSet rs = ps.executeQuery()) {
                        displayTable(rs);
                    }
                }

            } else if (option == 2) {

                System.out.print("Enter student name: ");
                String name = sc.nextLine().trim();

                sql = "SELECT * FROM students WHERE name LIKE ?";

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, "%" + name + "%");

                    try (ResultSet rs = ps.executeQuery()) {
                        displayTable(rs);
                    }
                }

            } else {
                System.out.println("Invalid search option!");
            }
        }
    }

    // 4. UPDATE STUDENT
    static void updateStudent() throws SQLException {

        System.out.println("\n--- UPDATE STUDENT ---");

        System.out.print("Enter student ID to update: ");
        int id = readInt();

        String checkSql = "SELECT * FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement check = con.prepareStatement(checkSql)) {

            check.setInt(1, id);

            try (ResultSet rs = check.executeQuery()) {

                if (!rs.next()) {
                    System.out.println("Student not found!");
                    return;
                }
            }

            System.out.println("Enter new details:");

            String name = readName();
            String email = readEmail();
            int age = readAge();
            String course = readCourse();
            double marks = readMarks();

            String sql = "UPDATE students SET name=?, email=?, age=?, course=?, marks=? WHERE id=?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setInt(3, age);
                ps.setString(4, course);
                ps.setDouble(5, marks);
                ps.setInt(6, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student updated successfully!");
                }
            }
        }
    }

    // 5. DELETE STUDENT
    static void deleteStudent() throws SQLException {

        System.out.println("\n--- DELETE STUDENT ---");

        System.out.print("Enter student ID to delete: ");
        int id = readInt();

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }
        }
    }

    // 6. DISPLAY TABLE METADATA
    static void displayMetadata() throws SQLException {

        System.out.println("\n--- STUDENT TABLE METADATA ---");

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData meta = rs.getMetaData();

            int columns = meta.getColumnCount();

            System.out.println("Total Columns: " + columns);

            System.out.println("---------------------------------------------");
            System.out.printf("%-20s %-20s%n", "COLUMN NAME", "DATA TYPE");
            System.out.println("---------------------------------------------");

            for (int i = 1; i <= columns; i++) {

                System.out.printf("%-20s %-20s%n",
                        meta.getColumnName(i),
                        meta.getColumnTypeName(i));
            }

            System.out.println("---------------------------------------------");
        }
    }

    // COMMON METHOD TO DISPLAY TABLE DATA
    static void displayTable(ResultSet rs) throws SQLException {

        ResultSetMetaData meta = rs.getMetaData();

        int columns = meta.getColumnCount();

        System.out.println();

        for (int i = 1; i <= columns; i++) {
            System.out.printf("%-18s", meta.getColumnName(i));
        }

        System.out.println();

        for (int i = 1; i <= columns; i++) {
            System.out.print("------------------");
        }

        System.out.println();

        boolean found = false;

        while (rs.next()) {

            found = true;

            for (int i = 1; i <= columns; i++) {

                Object value = rs.getObject(i);

                System.out.printf("%-18s",
                        value == null ? "NULL" : value.toString());
            }

            System.out.println();
        }

        if (!found) {
            System.out.println("No student records found!");
        }
    }
}
