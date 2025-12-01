package com.ibrahim.calculator;

import com.ibrahim.calculator.parser.ParserFactory;
import com.ibrahim.calculator.tokenizer.ArithmeticIntegerTokenizer;

import java.util.Scanner;

public class Application {
    static void run() {
        System.out.println("Application is running.");
        var tokenizer = new ArithmeticIntegerTokenizer();
        var parser = ParserFactory.createExpressionParser();
        var calculator = new Calculator(tokenizer, parser);
        prompt(calculator);
    }

    private static void prompt(Calculator calculator) {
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
                    System.out.print("Enter expression: ");
                    String expression = scanner.nextLine().trim();
                    try {
                        var result = calculator.calculate(expression);
                        System.out.println("Result: " + result);
                    } catch (Exception e) {
                        System.out.println("Error calculating expression: " + e.getMessage());
                    }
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
