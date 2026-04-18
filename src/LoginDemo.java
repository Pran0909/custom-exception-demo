import java.util.Scanner;

public class LoginDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = sc.next();
        System.out.print("Enter Password: ");
        String password = sc.next();

        try {
            validateLogin(username, password);
            System.out.println("Correct value submitted! Access Granted.");
        } catch (InvalidLoginException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void validateLogin(String user, String pass) throws InvalidLoginException {
        if (user.equals("admin") && pass.equals("12345")) {
            return;
        } else {
            throw new InvalidLoginException("Invalid credentials, please try again!");
        }
    }
}