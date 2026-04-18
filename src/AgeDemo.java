import java.util.Scanner;

public class AgeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        try {
            checkAge(age); //
            System.out.println("Correct value submitted! Registration successful.");
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage()); // 
        }
    }

    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("You must be 18+ to register"); //
        }
    }
}