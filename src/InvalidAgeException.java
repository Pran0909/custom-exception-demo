// Custom exception class for Age
public class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg); // Parent Exception class ko message pass karta hai
    }
}