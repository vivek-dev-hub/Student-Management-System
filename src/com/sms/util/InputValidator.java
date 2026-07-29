package com.sms.util;

import java.util.Scanner;

public class InputValidator {
    private static Scanner scanner = new Scanner(System.in);

    public static String readString(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) System.out.println("  [!] Input cannot be empty. Try again.");
        } while (input.isEmpty());
        return input;
    }

    public static String readOptionalString(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? null : input;
    }

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = Double.parseDouble(scanner.nextLine().trim());
                if (val < 0 || val > 10.0) {
                    System.out.println("  [!] GPA must be between 0.00 and 10.00.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number.");
            }
        }
    }

    public static String readEmail(String prompt) {
        String email;
        do {
            email = readString(prompt);
            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                System.out.println("  [!] Invalid email format. Try again.");
                email = "";
            }
        } while (email.isEmpty());
        return email;
    }

    public static String readPhone(String prompt) {
        System.out.print(prompt);
        String phone = scanner.nextLine().trim();
        return phone.isEmpty() ? null : phone;
    }

    public static String readGender(String prompt) {
        while (true) {
            System.out.print(prompt);
            String gender = scanner.nextLine().trim().toUpperCase();
            if (gender.equals("MALE") || gender.equals("FEMALE") || gender.equals("OTHER")) return gender;
            System.out.println("  [!] Gender must be: MALE, FEMALE, or OTHER");
        }
    }

    public static String readStatus(String prompt) {
        while (true) {
            System.out.print(prompt);
            String status = scanner.nextLine().trim().toUpperCase();
            if (status.equals("ACTIVE") || status.equals("INACTIVE") || status.equals("GRADUATED") || status.equals("SUSPENDED"))
                return status;
            System.out.println("  [!] Status must be: ACTIVE, INACTIVE, GRADUATED, or SUSPENDED");
        }
    }

    public static java.sql.Date readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String dateStr = scanner.nextLine().trim();
            try {
                return java.sql.Date.valueOf(dateStr);
            } catch (IllegalArgumentException e) {
                System.out.println("  [!] Invalid date format. Use YYYY-MM-DD (e.g. 2002-03-15)");
            }
        }
    }
}
