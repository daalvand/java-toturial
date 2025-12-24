package com.javatutorial.week1.task4;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * A program that demonstrates various string operations:
 * 1. Reverse a string
 * 2. Count vowels
 * 3. Remove duplicate characters
 */
public class StringOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("🔤 String Operations");
        System.out.println("--------------------");
        
        boolean continueRunning = true;
        
        while (continueRunning) {
            System.out.print("\nEnter a string: ");
            String input = scanner.nextLine();
            
            if (input.trim().isEmpty()) {
                System.out.println("⚠️ Please enter a non-empty string.");
                continue;
            }
            
            System.out.println("\n1. Reverse string");
            System.out.println("2. Count vowels");
            System.out.println("3. Remove duplicates");
            System.out.println("4. All operations");
            System.out.println("5. Enter new string");
            System.out.println("6. Exit");
            
            System.out.print("\nChoose an operation (1-6): ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.next(); // consume invalid input
                continue;
            }
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    System.out.println("\nReversed string: " + reverseString(input));
                    break;
                case 2:
                    System.out.println("\nNumber of vowels: " + countVowels(input));
                    break;
                case 3:
                    System.out.println("\nString with duplicates removed: " + removeDuplicates(input));
                    break;
                case 4:
                    System.out.println("\n--- All Operations ---");
                    System.out.println("Original string: " + input);
                    System.out.println("Reversed: " + reverseString(input));
                    System.out.println("Vowel count: " + countVowels(input));
                    System.out.println("Without duplicates: " + removeDuplicates(input));
                    break;
                case 5:
                    continue; // Will ask for a new string in the next iteration
                case 6:
                    continueRunning = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please select 1-6.");
            }
        }
        
        System.out.println("\nThank you for using String Operations! 👋");
        scanner.close();
    }
    
    /**
     * Reverses the input string
     */
    private static String reverseString(String str) {
        // Using StringBuilder for efficient string manipulation
        return new StringBuilder(str).reverse().toString();
    }
    
    /**
     * Counts the number of vowels in the string (case-insensitive)
     */
    private static int countVowels(String str) {
        int count = 0;
        String lowerStr = str.toLowerCase();
        String vowels = "aeiou";
        
        for (int i = 0; i < lowerStr.length(); i++) {
            if (vowels.indexOf(lowerStr.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Removes duplicate characters from the string while preserving order
     */
    private static String removeDuplicates(String str) {
        // Using LinkedHashSet to maintain insertion order and remove duplicates
        Set<Character> seen = new HashSet<>();
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            if (!seen.contains(currentChar)) {
                seen.add(currentChar);
                result.append(currentChar);
            }
        }
        
        return result.toString();
    }
}
