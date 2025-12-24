package com.javatutorial.week1.task2;

import java.util.Scanner;

/**
 * A program that calculates grades based on score input.
 * Demonstrates control flow using both if-else and switch statements.
 */
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("📊 Grade Calculator");
        System.out.println("------------------");
        
        // Get score input
        System.out.print("Enter your score (0-100): ");
        
        if (scanner.hasNextInt()) {
            int score = scanner.nextInt();
            
            // Validate score range
            if (score < 0 || score > 100) {
                System.out.println("❌ Error: Score must be between 0 and 100");
                return;
            }
            
            // Calculate grade using if-else
            String gradeIfElse = calculateGradeWithIfElse(score);
            
            // Calculate grade using switch
            String gradeSwitch = calculateGradeWithSwitch(score);
            
            // Display results
            System.out.println("\n📝 Results:");
            System.out.println("----------");
            System.out.printf("Score: %d/100%n", score);
            System.out.printf("Grade (if-else): %s%n", gradeIfElse);
            System.out.printf("Grade (switch):  %s%n", gradeSwitch);
            
        } else {
            System.out.println("❌ Invalid input. Please enter a number.");
        }
        
        scanner.close();
    }
    
    /**
     * Calculates grade using if-else statements
     */
    private static String calculateGradeWithIfElse(int score) {
        if (score >= 90) return "A";
        else if (score >= 80) return "B";
        else if (score >= 70) return "C";
        else if (score >= 60) return "D";
        else return "F";
    }
    
    /**
     * Calculates grade using switch expression (Java 14+)
     */
    private static String calculateGradeWithSwitch(int score) {
        return switch (score / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            default -> "F";
        };
    }
}
