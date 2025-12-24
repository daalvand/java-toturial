package com.javatutorial.week1.task1;

import java.util.Scanner;

/**
 * A simple program to demonstrate basic Java syntax, types, and input validation.
 * This program validates if a given age is within a reasonable range.
 */
public class AgeValidator {
    public static void main(String[] args) {
        // Create a Scanner object for reading input
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Welcome to Age Validator!");
        System.out.print("Please enter your age: ");
        
        // Check if the input is an integer
        if (scanner.hasNextInt()) {
            int age = scanner.nextInt();
            
            // Validate age range
            if (age > 0 && age <= 120) {
                System.out.println("✅ Valid age: " + age);
                
                // Demonstrate type casting
                double ageInMonths = (double) age * 12;
                System.out.printf("   That's approximately %.0f months!%n", ageInMonths);
                
                // Demonstrate boolean usage
                boolean isAdult = age >= 18;
                System.out.println("   Adult status: " + (isAdult ? "Yes" : "No"));
                
                // Demonstrate String vs primitive
                String ageString = String.valueOf(age);
                System.out.println("   Age as String: '" + ageString + "' (length: " + ageString.length() + ")");
                
            } else {
                System.out.println("❌ Invalid age. Please enter a number between 1 and 120.");
            }
        } else {
            System.out.println("❌ Invalid input. Please enter a valid number.");
        }
        
        // Close the scanner
        scanner.close();
    }
}
