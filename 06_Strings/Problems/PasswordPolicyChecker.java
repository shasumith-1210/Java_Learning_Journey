// Topic - 4 : Password Policy Checker

/*
 * PASSWORD POLICY CHECKER
 *
 * This educational program checks basic password properties.
 * It does not replace secure authentication or password storage.
 */

public class PasswordPolicyChecker {
    public static void main(String[] args) {
        String password = "Java@2026";

        // Checking Password Requirements
        boolean longEnough = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasLowercase = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[^A-Za-z0-9].*");

        // Displaying the Validation Result
        System.out.println("Length Requirement : " + longEnough);
        System.out.println("Uppercase Requirement : " + hasUppercase);
        System.out.println("Lowercase Requirement : " + hasLowercase);
        System.out.println("Digit Requirement : " + hasDigit);
        System.out.println("Special Character Requirement : " + hasSpecial);
        System.out.println("Policy Passed : " +
            (longEnough && hasUppercase && hasLowercase && hasDigit && hasSpecial));
    }
}
