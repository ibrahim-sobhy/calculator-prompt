package com.ibrahim.calculator;

import java.util.Scanner;

public class Application {
    static void run() {
        System.out.println("Application is running.");
        prompt();
    }

    private static void prompt() {
        Scanner scanner = new Scanner(System.in);
        try {
            while (true) {
                System.out.println("\n=== Menu ===");
                System.out.println("1. Calculate");
                System.out.println("2. Exit");
                System.out.print("Enter your choice: ");

                String choice = scanner.nextLine().trim();

                if (choice.equals("2") || choice.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting application. Goodbye!");
                    break;
                } else if (choice.equals("1") || choice.equalsIgnoreCase("calculate")) {
                   System.out.println("Performing calculation...");
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (java.util.NoSuchElementException e) {
            System.out.println("No input available. Exiting application.");
        } finally {
            scanner.close();
        }
    }

}
