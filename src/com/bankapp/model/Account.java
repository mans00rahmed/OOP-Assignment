package com.bankapp.model;

// Java 21 Sealed Class Requirement
public sealed abstract class Account
        permits CurrentAccount, PremiumAccount, SavingsAccount {

    protected String accountNumber;
    protected Customer customer;
    protected double balance;

    // Constructor
    public Account(String accountNumber, Customer customer, double balance) {
        this.accountNumber = accountNumber;   // uses this.
        this.customer = customer;
        this.balance = balance;
    }

    // Abstract methods → must be overridden by subclasses
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public void deposit(double amount, String note) {
        deposit(amount);  // reuses regular deposit
        System.out.println("Note: " + note);
    }

    // Encapsulation: getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    // Polymorphic display method
    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer: " + customer);
        System.out.println("Balance: " + balance);
    }
}
