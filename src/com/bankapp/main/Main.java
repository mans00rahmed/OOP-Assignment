package com.bankapp.main;

import com.bankapp.service.Bank;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.start();   // starts the menu
    }
}
