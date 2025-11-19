package com.bankapp.service;

import com.bankapp.model.*;
import com.bankapp.util.InputUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Bank {

    // Required concepts:
    // - final fields
    // - List / ArrayList
    // - defensive copying
    // - lambdas, method refs later
    private final List<Account> accounts = new ArrayList<>();
    private final List<Transaction> transactions = new ArrayList<>();


    // ==========================
    // Defensive Copy
    // ==========================
    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);    // defensive copy
    }


    // ==========================
    // Find Account (Predicate + Lambda)
    // ==========================
    private Account findAccount(String accountNumber) {

        Predicate<Account> match =
                acc -> acc.getAccountNumber().equals(accountNumber);  // lambda + effectively final

        return accounts.stream()
                .filter(match)
                .findFirst()
                .orElse(null);
    }


    // ==========================
    // Start Menu
    // ==========================
    public void start() {

        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Accounts");
            System.out.println("5. Exit");

            choice = InputUtil.getInt("Enter choice: ");

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> showAccounts();
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }


    // ==========================
    // Create Account
    // ==========================
    private void createAccount() {

        System.out.println("\n--- Create Account ---");

        var name = InputUtil.getString("Enter customer name: ");
        var id = InputUtil.getString("Enter customer ID: ");

        Customer customer = new Customer(name, id);  // immutable class

        var accNo = InputUtil.getString("Enter new account number: ");
        printAccountTypes();

        System.out.println("Select account type:");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        System.out.println("3. Premium");

        int choice = InputUtil.getInt("Enter choice: ");

        Account account = switch (choice) {
            case 1 -> new SavingsAccount(accNo, customer, 0);
            case 2 -> new CurrentAccount(accNo, customer, 0);
            case 3 -> new PremiumAccount(accNo, customer, 0);
            default -> {
                System.out.println("Invalid account type.");
                yield null;
            }
        };

        if (account != null) {
            accounts.add(account);
            System.out.println("Account created!");
        }
    }


    // ==========================
    // Deposit Money
    // ==========================
    private void deposit() {

        System.out.println("\n--- Deposit ---");

        var accNo = InputUtil.getString("Enter account number: ");
        var acc = findAccount(accNo);

        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        double amount = InputUtil.getDouble("Enter amount to deposit: ");

        acc.deposit(amount);   // polymorphism

        transactions.add(new Transaction(
                accNo,
                TransactionType.DEPOSIT,
                amount,
                java.time.LocalDateTime.now()
        ));

        System.out.println("Deposit successful!");
    }


    // ==========================
    // Withdraw Money
    // ==========================
    private void withdraw() {

        System.out.println("\n--- Withdraw ---");

        var accNo = InputUtil.getString("Enter account number: ");
        var acc = findAccount(accNo);

        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        double amount = InputUtil.getDouble("Enter amount to withdraw: ");

        acc.withdraw(amount);  // polymorphism

        transactions.add(new Transaction(
                accNo,
                TransactionType.WITHDRAW,
                amount,
                java.time.LocalDateTime.now()
        ));

        System.out.println("Withdrawal successful!");
    }


    // ==========================
    // Show All Accounts (Pattern Matching + Method Ref)
    // ==========================
    private void showAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.println("\n--- All Accounts ---");

        accounts.forEach(acc -> {

            acc.display();

            // Pattern Matching (Java 21)
            if (acc instanceof SavingsAccount sa) {
                System.out.println("Account Type: Savings");
            } else if (acc instanceof CurrentAccount ca) {
                System.out.println("Account Type: Current");
            } else if (acc instanceof PremiumAccount pa) {
                System.out.println("Account Type: Premium");
            }

            System.out.println("------------------------");
        });
    }

    private void printAccountTypes() {
        String[] types = {"Savings", "Current", "Premium"};
        System.out.println("Available Types:");

        for (var t : types) {  // LVTI also used
            System.out.println("- " + t);
        }
    }


}
