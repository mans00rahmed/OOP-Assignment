package com.bankapp.util;

import java.util.Scanner;

public final class InputUtil {

    private static final Scanner sc = new Scanner(System.in);

    // ======================
    // Get Integer
    // ======================
    public static int getInt(String message) {
        System.out.print(message);

        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }

    // ======================
    // Get Double
    // ======================
    public static double getDouble(String message) {
        System.out.print(message);

        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid amount. Try again: ");
            }
        }
    }

    // ======================
    // Get String
    // ======================
    public static String getString(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }
}

