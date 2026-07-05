import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static class Student {
        String name;
        double score;

        Student(String name, double score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("========================================");
        System.out.println("      STUDENT GRADE TRACKER");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudent(scanner, students);
                    break;
                case "2":
                    displaySummaryReport(students);
                    break;
                case "3":
                    displayStatistics(students);
                    break;
                case "4":
                    running = false;
                    System.out.println("Exiting Student Grade Tracker. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n----------------------------------------");
        System.out.println("1. Add Student Grade");
        System.out.println("2. Display Summary Report");
        System.out.println("3. Show Average / Highest / Lowest");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addStudent(Scanner scanner, ArrayList<Student> students) {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        double score = -1;
        while (score < 0 || score > 100) {
            System.out.print("Enter score (0-100): ");
            String input = scanner.nextLine().trim();
            try {
                score = Double.parseDouble(input);
                if (score < 0 || score > 100) {
                    System.out.println("Score must be between 0 and 100. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric score.");
                score = -1;
            }
        }

        students.add(new Student(name, score));
        System.out.println("Added: " + name + " -> " + score);
    }

    private static void displaySummaryReport(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }

        System.out.println("\n========== SUMMARY REPORT ==========");
        System.out.printf("%-20s %-10s%n", "Name", "Score");
        System.out.println("-------------------------------------");
        for (Student s : students) {
            System.out.printf("%-20s %-10.2f%n", s.name, s.score);
        }
        System.out.println("=====================================");
        System.out.println("Total students: " + students.size());
    }

    private static void displayStatistics(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students added yet. Add some grades first.");
            return;
        }

        double total = 0;
        double highest = Double.NEGATIVE_INFINITY;
        double lowest = Double.POSITIVE_INFINITY;
        String topStudent = "";
        String bottomStudent = "";

        for (Student s : students) {
            total += s.score;
            if (s.score > highest) {
                highest = s.score;
                topStudent = s.name;
            }
            if (s.score < lowest) {
                lowest = s.score;
                bottomStudent = s.name;
            }
        }

        double average = total / students.size();

        System.out.println("\n========== CLASS STATISTICS ==========");
        System.out.printf("Average Score : %.2f%n", average);
        System.out.printf("Highest Score : %.2f (%s)%n", highest, topStudent);
        System.out.printf("Lowest Score  : %.2f (%s)%n", lowest, bottomStudent);
        System.out.println("=======================================");
    }
}
