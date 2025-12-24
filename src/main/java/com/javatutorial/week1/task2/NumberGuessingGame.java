package com.javatutorial.week1.task2;

import java.util.Random;
import java.util.Scanner;

/**
 * A number guessing game that demonstrates different types of loops in Java.
 * The game generates a random number between 1-100 and the user has to guess it.
 */
public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        System.out.println("🎮 Number Guessing Game");
        System.out.println("----------------------");
        System.out.println("I'm thinking of a number between 1 and 100. Can you guess it?");
        
        // Generate a random number between 1-100
        int secretNumber = random.nextInt(100) + 1;
        int attempts = 0;
        final int MAX_ATTEMPTS = 10;
        boolean hasWon = false;
        
        System.out.println("\nYou have " + MAX_ATTEMPTS + " attempts to guess the number!");
        
        // Using while loop for the main game loop
        while (attempts < MAX_ATTEMPTS) {
            System.out.printf("\nAttempt %d/%d: ", attempts + 1, MAX_ATTEMPTS);
            
            // Input validation using do-while loop
            int guess;
            do {
                System.out.print("Enter your guess (1-100): ");
                while (!scanner.hasNextInt()) {
                    System.out.println("❌ Please enter a valid number!");
                    scanner.next(); // consume the invalid input
                    System.out.print("Enter your guess (1-100): ");
                }
                guess = scanner.nextInt();
                
                if (guess < 1 || guess > 100) {
                    System.out.println("❌ Please enter a number between 1 and 100!");
                }
            } while (guess < 1 || guess > 100);
            
            attempts++;
            
            // Check the guess
            if (guess == secretNumber) {
                hasWon = true;
                break;
            } else if (guess < secretNumber) {
                System.out.println("⬆️ Too low! Try a higher number.");
            } else {
                System.out.println("⬇️ Too high! Try a lower number.");
            }
            
            // Show remaining attempts
            int remaining = MAX_ATTEMPTS - attempts;
            if (remaining > 0) {
                System.out.println("You have " + remaining + " attempt" + (remaining > 1 ? "s" : "") + " left!");
            }
        }
        
        // Game over message
        System.out.println("\n" + "=".repeat(30));
        if (hasWon) {
            System.out.println("🎉 Congratulations! You've guessed the number " + secretNumber + " in " + attempts + " attempt" + (attempts > 1 ? "s" : "") + "!");
        } else {
            System.out.println("😢 Game Over! The number was " + secretNumber);
        }
        
        // Demonstrate for loop to show all possible scores
        System.out.println("\nScore Table:");
        System.out.println("-".repeat(20));
        System.out.println("Attempts | Score");
        System.out.println("--------|------");
        
        // Using for loop to display score table
        for (int i = 1; i <= MAX_ATTEMPTS; i++) {
            int score = (MAX_ATTEMPTS - i + 1) * 10;
            System.out.printf("%8d| %d%%\n", i, score);
            
            // Using enhanced for loop (just for demonstration)
            String[] stars = new String[i];
            java.util.Arrays.fill(stars, "*");
            // This is just to show for-each loop
            for (String star : stars) {
                // Just to use the variable
                assert star != null;
            }
        }
        
        scanner.close();
    }
}
