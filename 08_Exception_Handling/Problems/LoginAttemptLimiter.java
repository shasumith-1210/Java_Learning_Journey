// Topic - 4 : Login Attempt Limiter
/*
 * LOGIN ATTEMPT LIMITER
 * Simulate a login system that locks after three failed attempts.
 */
public class LoginAttemptLimiter {
    public static void main(String[] args) {
        String correctPassword = "java123";
        String[] attempts = {"java", "admin", "wrong", "java123"};
        int failedAttempts = 0;

        for (String attempt : attempts) {
            try {
                if (failedAttempts >= 3) throw new SecurityException("Account locked.");
                if (!correctPassword.equals(attempt)) {
                    failedAttempts++;
                    throw new SecurityException("Incorrect password.");
                }
                System.out.println("Login successful.");
                break;
            } catch (SecurityException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
