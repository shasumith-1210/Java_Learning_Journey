// Topic - 2 : String Declaration and Initialization

/*
 * STRING DECLARATION AND INITIALIZATION
 *
 * Strings can be created using literals or the new keyword.
 * String literals may be reused from the String pool.
 */

public class StringDeclarationAndInitialization {
    public static void main(String[] args) {
        // String Literal
        String firstName = "Aarav";
        String anotherName = "Aarav";

        // Using the new Keyword
        String city = new String("Mumbai");

        // Empty and Blank Strings
        String emptyText = "";
        String blankText = "   ";

        System.out.println(firstName);
        System.out.println(city);
        System.out.println("Same reference : " + (firstName == anotherName));
        System.out.println("Empty : " + emptyText.isEmpty());
        System.out.println("Blank : " + blankText.isBlank());
    }
}
