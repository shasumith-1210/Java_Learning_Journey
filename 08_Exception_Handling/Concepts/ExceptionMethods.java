// Topic - 14 : Exception Methods
/*
 * EXCEPTION METHODS
 * Throwable provides methods to inspect exception details and causes.
 */
public class ExceptionMethods {
    public static void main(String[] args) {
        try {
            throw new IllegalStateException("Operation is not allowed.");
        } catch (IllegalStateException e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Localized message: " + e.getLocalizedMessage());
            System.out.println("String: " + e.toString());
            System.out.println("Cause: " + e.getCause());
            System.out.println("Stack trace available: " + (e.getStackTrace().length > 0));
        }
    }
}
