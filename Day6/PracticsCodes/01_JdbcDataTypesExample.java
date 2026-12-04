import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Practice 1: JDBC Data Types
 * Demonstrates String, BigDecimal and java.sql.Date setters.
 * Pass an already-open JDBC Connection and ensure the products table exists.
 */
public class JdbcDataTypesExample {
    public static void insertProduct(Connection conn) throws SQLException {
        String sql = "INSERT INTO products (name, price, created_date) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "Laptop");
            pstmt.setBigDecimal(2, new BigDecimal("45999.50"));
            pstmt.setDate(3, java.sql.Date.valueOf("2026-11-25"));
            pstmt.executeUpdate();
        }
    }
}
