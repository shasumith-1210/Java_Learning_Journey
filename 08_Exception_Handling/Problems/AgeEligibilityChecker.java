// Topic - 6 : Age Eligibility Checker
/*
 * AGE ELIGIBILITY CHECKER
 * Validate age input and check eligibility for registration.
 */
class InvalidAgeException extends RuntimeException {
    InvalidAgeException(String message) { super(message); }
}
public class AgeEligibilityChecker {
    static void checkAge(int age) {
        if (age < 0 || age > 120) throw new InvalidAgeException("Age is outside the valid range.");
        if (age < 18) System.out.println("Not eligible.");
        else System.out.println("Eligible.");
    }

    public static void main(String[] args) {
        try {
            checkAge(17);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
