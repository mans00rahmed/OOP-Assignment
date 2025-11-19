package com.bankapp.model;

import com.bankapp.exception.InsufficientFundsException;

public final class CurrentAccount extends Account {

    private double overdraftLimit = 5000;

    public CurrentAccount(String accountNumber, Customer customer, double balance) {
        super(accountNumber, customer, balance);
    }

    @Override
    public void deposit(double amount) {
        this.balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= this.balance + overdraftLimit) {
            this.balance -= amount;
        } else {
            throw new RuntimeException(new InsufficientFundsException("Overdraft exceeded"));
        }
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Account Type: Current");
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}
