package com.javatutorial.week1.task3;

import java.util.Scanner;

/**
 * A simple calculator program that demonstrates method usage in Java.
 * Performs basic arithmetic operations: +, -, *, /, %
 */
public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("🧮 Simple Calculator");
        System.out.println("------------------");
        
        boolean continueCalculating = true;
        
        while (continueCalculating) {
            // Get first number
            double num1 = getNumber(scanner, "Enter first number: ");
            
            // Get operation
            char operation = getOperation(scanner);
            
            // Get second number
            double num2 = getNumber(scanner, "Enter second number: ");
            
            // Perform calculation
            double result = calculate(num1, num2, operation);
            
            // Display result
            System.out.printf("\nResult: %.2f %c %.2f = %.2f%n%n", 
                           num1, operation, num2, result);
            
            // Ask if user wants to continue
            System.out.print("Do you want to perform another calculation? (yes/no): ");
            String choice = scanner.next();
            continueCalculating = choice.equalsIgnoreCase("yes");
            System.out.println();
        }
        
        System.out.println("Thank you for using the calculator! 👋");
        scanner.close();
    }
    
    /**
     * Gets a valid number input from the user
     */
    private static double getNumber(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            } else {
                System.out.println("❌ Invalid input. Please enter a valid number.");
                scanner.next(); // consume invalid input
            }
        }
    }
    
    /**
     * Gets a valid arithmetic operation from the user
     */
    private static char getOperation(Scanner scanner) {
        while (true) {
            System.out.print("Enter operation (+, -, *, /, %): ");
            String input = scanner.next().trim();
            
            if (input.length() == 1) {
                char op = input.charAt(0);
                if (op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
                    return op;
                }
            }
            System.out.println("❌ Invalid operation. Please enter one of: +, -, *, /, %");
        }
    }
    
    /**
     * Performs the calculation based on the operation
     */
    private static double calculate(double num1, double num2, char operation) {
        return switch (operation) {
            case '+' -> add(num1, num2);
            case '-' -> subtract(num1, num2);
            case '*' -> multiply(num1, num2);
            case '/' -> divide(num1, num2);
            case '%' -> modulus(num1, num2);
            default -> {
                System.out.println("❌ Unsupported operation");
                yield 0;
            }
        };
    }
    
    // Basic arithmetic methods
    private static double add(double a, double b) {
        return a + b;
    }
    
    private static double subtract(double a, double b) {
        return a - b;
    }
    
    private static double multiply(double a, double b) {
        return a * b;
    }
    
    private static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("⚠️ Warning: Division by zero! Returning 0");
            return 0;
        }
        return a / b;
    }
    
    private static double modulus(double a, double b) {
        if (b == 0) {
            System.out.println("⚠️ Warning: Modulus by zero! Returning 0");
            return 0;
        }
        return a % b;
    }
}
