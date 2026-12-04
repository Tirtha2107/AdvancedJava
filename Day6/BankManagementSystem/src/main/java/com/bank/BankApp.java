
package com.bank;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankApp {

    private static final Scanner sc = new Scanner(System.in);

    private static final AccountDAO accountDAO = new AccountDAO();

    private static final TransactionDAO transactionDAO =
            new TransactionDAO();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("    BANK ACCOUNT MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Fund Transfer");
            System.out.println("5. View Account Details");
            System.out.println("6. View All Accounts");
            System.out.println("7. Mini Statement");
            System.out.println("8. Batch Create Accounts");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    createAccount();
                    break;

                case 2:
                    depositMoney();
                    break;

                case 3:
                    withdrawMoney();
                    break;

                case 4:
                    transferMoney();
                    break;

                case 5:
                    viewAccount();
                    break;

                case 6:
                    accountDAO.getAllAccounts();
                    break;

                case 7:
                    miniStatement();
                    break;

                case 8:
                    batchCreateAccounts();
                    break;

                case 9:
                    System.out.println("Thank you for using our Bank!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 9);

        sc.close();
    }

    // 1. CREATE ACCOUNT

    private static void createAccount() {

        try {

            System.out.println("\n--- CREATE NEW ACCOUNT ---");

            System.out.print("Enter Account Holder Name: ");
            String name = readNonEmptyString();

            System.out.print("Enter Email: ");
            String email = readNonEmptyString();

            System.out.print("Enter Opening Balance: ");
            BigDecimal balance = readAmount();

            System.out.println("Select Account Type:");
            System.out.println("1. Savings");
            System.out.println("2. Current");

            System.out.print("Enter choice: ");
            int typeChoice = readInt();

            String type;

            if (typeChoice == 1) {
                type = "Savings";
            } else if (typeChoice == 2) {
                type = "Current";
            } else {
                System.out.println("Invalid account type!");
                return;
            }

            Account account = new Account(
                    name,
                    email,
                    balance,
                    type,
                    new Date(System.currentTimeMillis())
            );

            accountDAO.createAccount(account);

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. DEPOSIT MONEY

    private static void depositMoney() {

        try {

            System.out.print("Enter Account ID: ");
            int id = readInt();

            System.out.print("Enter Deposit Amount: ");
            BigDecimal amount = readAmount();

            accountDAO.depositMoney(id, amount);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. WITHDRAW MONEY

    private static void withdrawMoney() {

        try {

            System.out.print("Enter Account ID: ");
            int id = readInt();

            System.out.print("Enter Withdrawal Amount: ");
            BigDecimal amount = readAmount();

            accountDAO.withdrawMoney(id, amount);

        } catch (InsufficientBalanceException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. FUND TRANSFER

    private static void transferMoney() {

        try {

            System.out.print("Enter Sender Account ID: ");
            int from = readInt();

            System.out.print("Enter Receiver Account ID: ");
            int to = readInt();

            System.out.print("Enter Transfer Amount: ");
            BigDecimal amount = readAmount();

            accountDAO.transferMoney(from, to, amount);

        } catch (InsufficientBalanceException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // 5. VIEW ACCOUNT DETAILS

    private static void viewAccount() {

        System.out.print("Enter Account ID: ");
        int id = readInt();

        Account account = accountDAO.getAccountById(id);

        if (account != null) {

            System.out.println("\n======= ACCOUNT DETAILS =======");

            System.out.println("Account ID: " + account.getAccountId());

            System.out.println("Holder Name: "
                    + account.getAccountHolder());

            System.out.println("Email: " + account.getEmail());

            System.out.println("Balance: ₹" + account.getBalance());

            System.out.println("Account Type: "
                    + account.getAccountType());

            System.out.println("Created Date: "
                    + account.getCreatedDate());

        } else {

            System.out.println("Account not found!");
        }
    }

    // 6. MINI STATEMENT

    private static void miniStatement() {

        System.out.print("Enter Account ID: ");
        int id = readInt();

        transactionDAO.getMiniStatement(id);
    }

    // 7. BATCH CREATE ACCOUNTS

    private static void batchCreateAccounts() {

        try {

            System.out.print("How many accounts do you want to create? ");

            int count = readInt();

            if (count <= 0 || count > 100) {
                System.out.println("Enter a number between 1 and 100.");
                return;
            }

            List<Account> accounts = new ArrayList<>();

            for (int i = 1; i <= count; i++) {

                System.out.println("\nAccount " + i);

                System.out.print("Enter Name: ");
                String name = readNonEmptyString();

                System.out.print("Enter Email: ");
                String email = readNonEmptyString();

                System.out.print("Enter Opening Balance: ");
                BigDecimal balance = readAmount();

                System.out.print("Enter Account Type (Savings/Current): ");
                String type = readNonEmptyString();

                if (!type.equalsIgnoreCase("Savings")
                        && !type.equalsIgnoreCase("Current")) {

                    throw new IllegalArgumentException(
                            "Account type must be Savings or Current.");
                }

                Account account = new Account(
                        name,
                        email,
                        balance,
                        type,
                        new Date(System.currentTimeMillis())
                );

                accounts.add(account);
            }

            accountDAO.batchCreateAccounts(accounts);

        } catch (Exception e) {

            System.out.println("Batch Error: " + e.getMessage());
        }
    }

    // INPUT HELPERS

    private static int readInt() {

        while (true) {

            try {

                int value = Integer.parseInt(sc.nextLine().trim());

                return value;

            } catch (NumberFormatException e) {

                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static BigDecimal readAmount() {

        while (true) {

            try {

                BigDecimal amount =
                        new BigDecimal(sc.nextLine().trim());

                if (amount.compareTo(BigDecimal.ZERO) <= 0) {

                    System.out.print(
                            "Amount must be greater than zero. Enter again: ");

                    continue;
                }

                return amount;

            } catch (NumberFormatException e) {

                System.out.print("Enter a valid amount: ");
            }
        }
    }

    private static String readNonEmptyString() {

        while (true) {

            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.print("This field cannot be empty. Enter again: ");
        }
    }
}
