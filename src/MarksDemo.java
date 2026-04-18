import java.util.Scanner;

public class MarksDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Marks (0-100): ");
        int marks = sc.nextInt();

        try {
            validateMarks(marks);
            // Success Message if no exception is thrown
            System.out.println("Status: Correct value submitted! Marks recorded successfully.");
        } catch (MarksOutOfRangeException e) {
            // Handling the custom error
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }

    // Method to check the logic 
    public static void validateMarks(int marks) throws MarksOutOfRangeException {
        if (marks < 0 || marks > 100) {
            throw new MarksOutOfRangeException("Marks must be between 0 and 100!");
        } else {
            System.out.println("Valid marks: " + marks);
        }
    }
}