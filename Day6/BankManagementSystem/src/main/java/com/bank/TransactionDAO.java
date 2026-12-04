
package com.bank;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDAO {

    // 1. INSERT TRANSACTION
    // Uses the same connection as AccountDAO.
    // This ensures transaction records are committed or rolled back
    // together with the account balance changes.

    public void recordTransaction(Connection con,
                                  int accountId,
                                  String type,
                                  BigDecimal amount,
                                  String description)
            throws SQLException {

        String sql = "INSERT INTO transactions "
                + "(account_id, txn_type, amount, description) "
                + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            ps.setString(2, type);
            ps.setBigDecimal(3, amount);
            ps.setString(4, description);

            ps.executeUpdate();
        }
    }

    // 2. VIEW MINI STATEMENT (LAST 5 TRANSACTIONS)

    public void getMiniStatement(int accountId) {

        String sql = "SELECT * FROM transactions "
                + "WHERE account_id = ? "
                + "ORDER BY txn_date DESC LIMIT 5";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n======= MINI STATEMENT =======");

                System.out.printf("%-10s %-12s %-12s %-22s %-30s%n",
                        "Txn ID", "Type", "Amount", "Date", "Description");

                while (rs.next()) {

                    System.out.printf("%-10d %-12s %-12s %-22s %-30s%n",
                            rs.getInt("txn_id"),
                            rs.getString("txn_type"),
                            rs.getBigDecimal("amount"),
                            rs.getTimestamp("txn_date"),
                            rs.getString("description"));
                }
            }

        } catch (SQLException e) {

            AccountDAO.displaySQLException(e);
        }
    }
}
