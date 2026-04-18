import java.util.Scanner;

public class BankDemo {
    static int balance = 1000; // Initial balance

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");
        int amount = sc.nextInt();

        try {
            withdraw(amount);
            System.out.println("Correct value submitted! Transaction successful.");
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void withdraw(int amount) throws InsufficientBalanceException {
        if (balance < amount) {
            throw new InsufficientBalanceException("Not enough balance to withdraw!");
        } else {
            balance -= amount;
            System.out.println("New Balance: " + balance);
        }
    }
}