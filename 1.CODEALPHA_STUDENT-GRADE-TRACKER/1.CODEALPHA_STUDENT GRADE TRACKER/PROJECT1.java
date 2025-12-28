import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> grades = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");
        System.out.println("Instructions: Enter student grades one by one. Enter -1 to finish.");

        while (true) {
            System.out.print("Enter grade: ");
            // Check if input is an integer to prevent crashes
            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();
                
                if (input == -1) {
                    break;
                } else if (input < 0 || input > 100) {
                    System.out.println("Please enter a valid grade between 0 and 100.");
                } else {
                    grades.add(input);
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        }

        if (grades.isEmpty()) {
            System.out.println("No grades were entered. System exiting.");
        } else {
            int total = 0;
            int highest = grades.get(0);
            int lowest = grades.get(0);

            for (int grade : grades) {
                total += grade;
                if (grade > highest) {
                    highest = grade;
                }
                if (grade < lowest) {
                    lowest = grade;
                }
            }

            double average = (double) total / grades.size();

            System.out.println("\n--- Final Grade Report ---");
            System.out.println("Total Students: " + grades.size());
            System.out.printf("Average Score:  %.2f\n", average);
            System.out.println("Highest Grade:  " + highest);
            System.out.println("Lowest Grade:   " + lowest);
        }

        scanner.close();
    }
}