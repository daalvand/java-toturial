package com.javatutorial.week1.task5;

import java.util.*;

/**
 * A Student Grade Manager that combines all Week 1 concepts:
 * 1. Variables and data types
 * 2. Control flow (if-else, switch, loops)
 * 3. Methods and parameter passing
 * 4. String and array operations
 */
public class StudentGradeManager {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Student> students = new ArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("🎓 Student Grade Manager");
        System.out.println("=======================\n");
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getIntInput("\nEnter your choice (1-6): ", 1, 6);
            
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> calculateClassAverage();
                case 4 -> findTopStudent();
                case 5 -> analyzeGrades();
                case 6 -> {
                    System.out.println("\n👋 Thank you for using Student Grade Manager!");
                    running = false;
                }
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n📋 Menu:");
        System.out.println("1. Add a new student");
        System.out.println("2. View all students");
        System.out.println("3. Calculate class average");
        System.out.println("4. Find top student");
        System.out.println("5. Analyze grades");
        System.out.println("6. Exit");
    }
    
    private static void addStudent() {
        System.out.println("\n➕ Add New Student");
        System.out.println("-----------------");
        
        String name = getStringInput("Enter student name: ");
        int age = getIntInput("Enter student age: ", 5, 25);
        
        // Generate a random student ID (demonstrating String operations)
        String id = generateStudentId(name, students.size() + 1);
        
        // Get grades for 5 subjects
        double[] grades = new double[5];
        String[] subjects = {"Math", "Science", "History", "English", "Art"};
        
        System.out.println("\nEnter grades (0-100) for each subject:");
        for (int i = 0; i < subjects.length; i++) {
            grades[i] = getDoubleInput(subjects[i] + ": ", 0, 100);
        }
        
        students.add(new Student(id, name, age, grades));
        System.out.println("\n✅ Student added successfully!");
        System.out.println("Student ID: " + id);
    }
    
    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("\nNo students found. Add some students first!");
            return;
        }
        
        System.out.println("\n👥 All Students");
        System.out.println("-".repeat(80));
        System.out.printf("%-10s %-20s %-5s %-10s %-10s %-10s %-10s %-10s\n", 
                         "ID", "Name", "Age", "Math", "Science", "History", "English", "Art");
        System.out.println("-".repeat(80));
        
        for (Student student : students) {
            System.out.printf("%-10s %-20s %-5d", 
                            student.getId(), student.getName(), student.getAge());
            
            for (double grade : student.getGrades()) {
                System.out.printf("%-10.1f", grade);
            }
            System.out.println();
        }
    }
    
    private static void calculateClassAverage() {
        if (students.isEmpty()) {
            System.out.println("\nNo students found. Add some students first!");
            return;
        }
        
        double total = 0;
        int count = 0;
        
        for (Student student : students) {
            for (double grade : student.getGrades()) {
                total += grade;
                count++;
            }
        }
        
        double average = total / count;
        System.out.printf("\n📊 Class Average: %.1f%%\n", average);
        System.out.println("Grade: " + getLetterGrade(average));
    }
    
    private static void findTopStudent() {
        if (students.isEmpty()) {
            System.out.println("\nNo students found. Add some students first!");
            return;
        }
        
        Student topStudent = students.get(0);
        double maxAverage = topStudent.calculateAverage();
        
        for (int i = 1; i < students.size(); i++) {
            double currentAvg = students.get(i).calculateAverage();
            if (currentAvg > maxAverage) {
                topStudent = students.get(i);
                maxAverage = currentAvg;
            }
        }
        
        System.out.println("\n🏆 Top Student");
        System.out.println("-".repeat(30));
        System.out.println("ID: " + topStudent.getId());
        System.out.println("Name: " + topStudent.getName());
        System.out.printf("Average: %.1f%%\n", maxAverage);
        System.out.println("Grade: " + getLetterGrade(maxAverage));
    }
    
    private static void analyzeGrades() {
        if (students.isEmpty()) {
            System.out.println("\nNo students found. Add some students first!");
            return;
        }
        
        System.out.println("\n📈 Grade Analysis");
        System.out.println("-".repeat(30));
        
        String[] subjects = {"Math", "Science", "History", "English", "Art"};
        
        for (int i = 0; i < subjects.length; i++) {
            double sum = 0;
            double max = Double.MIN_VALUE;
            double min = Double.MAX_VALUE;
            
            for (Student student : students) {
                double grade = student.getGrades()[i];
                sum += grade;
                max = Math.max(max, grade);
                min = Math.min(min, grade);
            }
            
            double avg = sum / students.size();
            System.out.printf("%s - Avg: %.1f%%, High: %.1f%%, Low: %.1f%%\n",
                            subjects[i], avg, max, min);
        }
    }
    
    // Helper methods
    private static String generateStudentId(String name, int count) {
        // Example: JOHNDOE-001
        String prefix = name.replaceAll("\\s+", "").toUpperCase();
        if (prefix.length() > 6) {
            prefix = prefix.substring(0, 6);
        }
        return String.format("%s-%03d", prefix, count);
    }
    
    private static String getLetterGrade(double percentage) {
        return switch ((int) (percentage / 10)) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            default -> "F";
        };
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("❌ Please enter a number between %d and %d.\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
    }
    
    private static double getDoubleInput(String prompt, double min, double max) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("❌ Please enter a number between %.1f and %.1f.\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
    }
    
    // Student inner class
    private static class Student {
        private final String id;
        private final String name;
        private final int age;
        private final double[] grades;
        
        public Student(String id, String name, int age, double[] grades) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.grades = grades;
        }
        
        public String getId() { return id; }
        public String getName() { return name; }
        public int getAge() { return age; }
        public double[] getGrades() { return grades; }
        
        public double calculateAverage() {
            double sum = 0;
            for (double grade : grades) {
                sum += grade;
            }
            return sum / grades.length;
        }
    }
}
