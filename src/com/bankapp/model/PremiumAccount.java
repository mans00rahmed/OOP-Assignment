package com.bankapp.model;

public final class PremiumAccount extends Account {

    private double bonusRate = 0.10; // 10% bonus on deposits

    public PremiumAccount(String accountNumber, Customer customer, double balance) {
        super(accountNumber, customer, balance);
    }

    @Override
    public void deposit(double amount) {
        double bonus = amount * bonusRate;
        this.balance += (amount + bonus);
        System.out.println("Premium deposit bonus: " + bonus);
    }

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
        super.display();
        System.out.println("Account Type: Premium");
        System.out.println("Bonus Rate: " + bonusRate);
    }
}
