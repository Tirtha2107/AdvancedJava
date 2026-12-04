package com.bank;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class AccountDAO {

    private TransactionDAO transactionDAO = new TransactionDAO();

    // 1. CREATE NEW ACCOUNT
    public void createAccount(Account account) {

        String sql = "INSERT INTO accounts "
                + "(account_holder, email, balance, account_type, created_date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, account.getAccountHolder());
            ps.setString(2, account.getEmail());
            ps.setBigDecimal(3, account.getBalance());
            ps.setString(4, account.getAccountType());
            ps.setDate(5, account.getCreatedDate());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    account.setAccountId(rs.getInt(1));
                    System.out.println("Account Created Successfully!");
                    System.out.println("Account ID: " + account.getAccountId());
                }
            }

        } catch (SQLException e) {
            displaySQLException(e);
        }
    }

    // 2. DEPOSIT MONEY
    public void depositMoney(int accountId, BigDecimal amount)
            throws SQLException {

        validateAmount(amount);

        String sql = "UPDATE accounts SET balance = balance + ? "
                + "WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setBigDecimal(1, amount);
                ps.setInt(2, accountId);

                int rows = ps.executeUpdate();

                if (rows == 0) {
                    throw new SQLException("Account not found!");
                }

                transactionDAO.recordTransaction(
                        con, accountId, "CREDIT",
                        amount, "Money Deposited");

                con.commit();

                System.out.println("Money Deposited Successfully!");

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // 3. WITHDRAW MONEY
    public void withdrawMoney(int accountId, BigDecimal amount)
            throws SQLException, InsufficientBalanceException {

        validateAmount(amount);

        String selectSQL =
                "SELECT balance FROM accounts WHERE account_id = ? FOR UPDATE";

        String updateSQL =
                "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                BigDecimal currentBalance;

                try (PreparedStatement ps = con.prepareStatement(selectSQL)) {

                    ps.setInt(1, accountId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException("Account not found!");
                        }

                        currentBalance = rs.getBigDecimal("balance");
                    }
                }

                if (currentBalance.compareTo(amount) < 0) {
                    throw new InsufficientBalanceException(
                            "Insufficient Balance! Available: ₹"
                                    + currentBalance);
                }

                try (PreparedStatement ps = con.prepareStatement(updateSQL)) {

                    ps.setBigDecimal(1, amount);
                    ps.setInt(2, accountId);
                    ps.executeUpdate();
                }

                transactionDAO.recordTransaction(
                        con, accountId, "DEBIT",
                        amount, "Money Withdrawn");

                con.commit();

                System.out.println("Withdrawal Successful!");

            } catch (SQLException | InsufficientBalanceException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // 4. FUND TRANSFER
    public void transferMoney(int fromAccount, int toAccount,
                              BigDecimal amount)
            throws SQLException, InsufficientBalanceException {

        validateAmount(amount);

        if (fromAccount == toAccount) {
            throw new IllegalArgumentException(
                    "Source and destination accounts must be different.");
        }

        String selectSQL =
                "SELECT balance FROM accounts WHERE account_id = ? FOR UPDATE";

        String debitSQL =
                "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

        String creditSQL =
                "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                BigDecimal senderBalance;

                // Lock and check sender account
                try (PreparedStatement ps = con.prepareStatement(selectSQL)) {

                    ps.setInt(1, fromAccount);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException("Sender account not found!");
                        }

                        senderBalance = rs.getBigDecimal("balance");
                    }
                }

                if (senderBalance.compareTo(amount) < 0) {
                    throw new InsufficientBalanceException(
                            "Insufficient balance for transfer!");
                }

                // Check receiver account
                try (PreparedStatement ps = con.prepareStatement(selectSQL)) {

                    ps.setInt(1, toAccount);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException("Receiver account not found!");
                        }
                    }
                }

                // Debit sender
                try (PreparedStatement ps = con.prepareStatement(debitSQL)) {

                    ps.setBigDecimal(1, amount);
                    ps.setInt(2, fromAccount);
                    ps.executeUpdate();
                }

                // Credit receiver
                try (PreparedStatement ps = con.prepareStatement(creditSQL)) {

                    ps.setBigDecimal(1, amount);
                    ps.setInt(2, toAccount);
                    ps.executeUpdate();
                }

                // Record both transactions
                transactionDAO.recordTransaction(
                        con, fromAccount, "DEBIT",
                        amount, "Transfer to Account " + toAccount);

                transactionDAO.recordTransaction(
                        con, toAccount, "CREDIT",
                        amount, "Transfer from Account " + fromAccount);

                con.commit();

                System.out.println("Fund Transfer Successful!");

            } catch (SQLException | InsufficientBalanceException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // 5. VIEW SINGLE ACCOUNT
    public Account getAccountById(int accountId) {

        String sql = "SELECT * FROM accounts WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Account account = new Account();

                    account.setAccountId(rs.getInt("account_id"));
                    account.setAccountHolder(rs.getString("account_holder"));
                    account.setEmail(rs.getString("email"));
                    account.setBalance(rs.getBigDecimal("balance"));
                    account.setAccountType(rs.getString("account_type"));
                    account.setCreatedDate(rs.getDate("created_date"));

                    return account;
                }
            }

        } catch (SQLException e) {
            displaySQLException(e);
        }

        return null;
    }

    // 6. VIEW ALL ACCOUNTS
    public void getAllAccounts() {

        String sql = "SELECT * FROM accounts";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData meta = rs.getMetaData();

            int columns = meta.getColumnCount();

            System.out.println("\n========== ALL BANK ACCOUNTS ==========");

            for (int i = 1; i <= columns; i++) {
                System.out.printf("%-20s", meta.getColumnName(i));
            }

            System.out.println();

            while (rs.next()) {

                for (int i = 1; i <= columns; i++) {
                    System.out.printf("%-20s", rs.getString(i));
                }

                System.out.println();
            }

        } catch (SQLException e) {
            displaySQLException(e);
        }
    }

    // 7. BATCH CREATE ACCOUNTS
    public void batchCreateAccounts(List<Account> accounts)
            throws SQLException {

        String sql = "INSERT INTO accounts "
                + "(account_holder, email, balance, account_type, created_date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                for (Account account : accounts) {

                    if (account.getBalance() == null
                            || account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
                        throw new IllegalArgumentException("Invalid opening balance.");
                    }

                    ps.setString(1, account.getAccountHolder());
                    ps.setString(2, account.getEmail());
                    ps.setBigDecimal(3, account.getBalance());
                    ps.setString(4, account.getAccountType());
                    ps.setDate(5, account.getCreatedDate());

                    ps.addBatch();
                }

                int[] results = ps.executeBatch();

                con.commit();

                System.out.println(results.length
                        + " Accounts Created Successfully!");

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // VALIDATE AMOUNT
    private void validateAmount(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero!");
        }
    }

    // DISPLAY SQL EXCEPTION
    public static void displaySQLException(SQLException e) {

        System.out.println("\nDatabase Error!");
        System.out.println("Error Code: " + e.getErrorCode());
        System.out.println("SQL State: " + e.getSQLState());
        System.out.println("Message: " + e.getMessage());
    }
}

