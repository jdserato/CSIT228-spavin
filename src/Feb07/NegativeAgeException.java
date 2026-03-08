package Feb07;

public class NegativeAgeException extends Exception {
    public NegativeAgeException(int age) {
        super("Your age cannot be negative: " + age);
    }
}
