// Topic - 9 : String Formatting

/*
 * STRING FORMATTING
 *
 * Formatting creates readable text using placeholders and values.
 * String.format() and formatted() support formatted output.
 */

public class StringFormatting {
    public static void main(String[] args) {
        String name = "Aarav";
        int age = 20;
        double percentage = 87.456;

        // Formatting Different Data Types
        String result = String.format("Name: %s | Age: %d | Score: %.2f", name, age, percentage);
        System.out.println(result);

        // Width and Alignment
        System.out.println(String.format("ID: %05d", 42));
        System.out.println(String.format("%-12s %8.2f", "Java", 499.5));

        // formatted() Instance Method
        System.out.println("Student: %s, Age: %d".formatted(name, age));
    }
}
