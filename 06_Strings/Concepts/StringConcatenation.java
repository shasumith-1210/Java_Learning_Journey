// Topic - 6 : String Concatenation

/*
 * STRING CONCATENATION
 *
 * Concatenation combines multiple strings into one String.
 * Java supports +, concat(), and String.join().
 */

public class StringConcatenation {
    public static void main(String[] args) {
        String firstName = "Aarav";
        String lastName = "Shah";

        // Using the + Operator
        String fullName = firstName + " " + lastName;
        System.out.println("Full Name : " + fullName);

        // Using concat()
        String greeting = "Hello, ".concat(firstName);
        System.out.println(greeting);

        // Joining Multiple Strings
        String skills = String.join(", ", "Java", "SQL", "Python");
        System.out.println("Skills : " + skills);
    }
}
