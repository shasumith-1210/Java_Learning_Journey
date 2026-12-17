// Topic - 15 : Assertions
/*
 * ASSERTIONS
 * Assertions test assumptions during development.
 * Enable them with: java -ea Assertions
 */
public class Assertions {
    public static void main(String[] args) {
        int age = 20;
        assert age >= 0 : "Age cannot be negative.";
        System.out.println("Age: " + age);
    }
}
