// Topic - 6 : throw Keyword
/*
 * THROW KEYWORD
 * throw is used to explicitly create and throw an exception.
 */
public class ThrowKeyword {
    static void validateAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be at least 18.");
        }
        System.out.println("Eligible.");
    }

    public static void main(String[] args) {
        try {
            validateAge(16);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
