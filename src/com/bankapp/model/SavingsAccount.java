package com.bankapp.model;

public final class SavingsAccount extends Account {

    private double interestRate = 0.05;  // 5%

    // Constructor
    public SavingsAccount(String accountNumber, Customer customer, double balance) {
        super(accountNumber, customer, balance);   // calls parent constructor
    }

    // Overridden deposit method
    @Override
    public void deposit(double amount) {
        double interest = amount * interestRate;
        this.balance += (amount + interest);
        System.out.println("SavingsAccount deposit: Added interest of " + interest);
    }

    // Overridden withdraw method
    @Override
    public void withdraw(double amount) {
        if (amount <= this.balance) {
            this.balance -= amount;
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    @Override
    public void display() {
        super.display();  // call parent display()
        System.out.println("Account Type: Savings");
        System.out.println("Interest Rate: " + interestRate);
    }
}
