// Step 1: Create the custom exception class 
public class MarksOutOfRangeException extends Exception {
    public MarksOutOfRangeException(String msg) {
        super(msg);
    }
}