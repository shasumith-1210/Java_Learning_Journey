// Topic - 1 : Introduction to Strings

/*
 * STRING INTRODUCTION
 *
 * A String is a sequence of characters represented by the String class.
 * Strings are objects and are immutable in Java.
 */

public class StringIntroduction {
    public static void main(String[] args) {
        String language = "Java";
        String message = new String("Welcome to Java");

        // Displaying Strings
        System.out.println("Language : " + language);
        System.out.println("Message : " + message);

        // String Length
        System.out.println("Length : " + language.length());

        // Empty and Blank Checks
        System.out.println("Is Empty : " + language.isEmpty());
        System.out.println("Is Blank : " + "   ".isBlank());
    }
}
