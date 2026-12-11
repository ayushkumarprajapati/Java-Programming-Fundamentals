// Handle built-in and custom exceptions.
public class ExceptionHandlingDemo {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) { super(message); }
    }
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be at least 18");
        System.out.println("Age accepted");
    }
    public static void main(String[] args) {
        try {
            int number = Integer.parseInt("abc");
            System.out.println(number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid integer");
        }
        try {
            validateAge(16);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Validation finished");
        }
    }
}
