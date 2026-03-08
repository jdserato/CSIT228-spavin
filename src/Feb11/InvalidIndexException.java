package Feb11;

public class InvalidIndexException extends RuntimeException {
    public InvalidIndexException(String message) {
        super(message);
    }
    public InvalidIndexException() {
        super("message");
    }
    public InvalidIndexException(int n) {
        super("message");
    }
}
