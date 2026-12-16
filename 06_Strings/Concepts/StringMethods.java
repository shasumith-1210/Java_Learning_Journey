// Topic - 5 : String Class Methods

/*
 * STRING CLASS METHODS
 *
 * The String class provides methods for inspecting, searching,
 * extracting, comparing, and transforming text.
 */

import java.util.Arrays;

public class StringMethods {
    public static void main(String[] args) {
        String text = "  Java Programming  ";
        String sample = "Java is useful. Java is popular.";

        // Length and Character Access Methods
        System.out.println("length() : " + text.length());
        System.out.println("charAt() : " + text.charAt(2));
        System.out.println("toCharArray() : " + Arrays.toString("Java".toCharArray()));
        System.out.println("codePointAt() : " + "Java".codePointAt(1));
        System.out.println("codePointBefore() : " + "Java".codePointBefore(2));
        System.out.println("codePointCount() : " + "Java".codePointCount(0, 4));
        System.out.println("offsetByCodePoints() : " + "Java".offsetByCodePoints(0, 2));

        // Checking and Searching Methods
        System.out.println("isEmpty() : " + "".isEmpty());
        System.out.println("isBlank() : " + "   ".isBlank());
        System.out.println("contains() : " + sample.contains("useful"));
        System.out.println("startsWith() : " + sample.startsWith("Java"));
        System.out.println("endsWith() : " + sample.endsWith("."));
        System.out.println("indexOf() : " + sample.indexOf("Java"));
        System.out.println("lastIndexOf() : " + sample.lastIndexOf("Java"));
        System.out.println("matches() : " + "12345".matches("\\d+"));

        // Extracting Methods
        System.out.println("substring() : " + sample.substring(8, 14));
        System.out.println("subSequence() : " + sample.subSequence(8, 14));

        // Replacing and Case Conversion Methods
        System.out.println("replace() : " + sample.replace("Java", "Python"));
        System.out.println("replaceFirst() : " + sample.replaceFirst("Java", "Python"));
        System.out.println("replaceAll() : " + sample.replaceAll("Java", "Python"));
        System.out.println("toUpperCase() : " + "java".toUpperCase());
        System.out.println("toLowerCase() : " + "JAVA".toLowerCase());

        // Whitespace Methods
        System.out.println("trim() : '" + text.trim() + "'");
        System.out.println("strip() : '" + text.strip() + "'");
        System.out.println("stripLeading() : '" + text.stripLeading() + "'");
        System.out.println("stripTrailing() : '" + text.stripTrailing() + "'");

        // Splitting, Joining, and Repeating Methods
        System.out.println("split() : " + Arrays.toString("red,green,blue".split(",")));
        System.out.println("join() : " + String.join(" | ", "Java", "SQL", "Python"));
        System.out.println("repeat() : " + "Hi ".repeat(3));

        // Conversion and Formatting Methods
        System.out.println("valueOf() : " + String.valueOf(125));
        System.out.println("format() : " + String.format("Price: %.2f", 249.5));
        System.out.println("formatted() : " + "Name: %s".formatted("Aarav"));

        // Other Useful Methods
        System.out.println("intern() : " + "Java".intern());
        System.out.println("lines() : " + "one\\ntwo".lines().count());
        System.out.println("indent() : " + "Java".indent(4).replace(" ", "."));
        System.out.println("transform() : " + "java".transform(String::toUpperCase));
        System.out.println("translateEscapes() : " + "Line\\nBreak".translateEscapes());
        System.out.println("stripIndent() : " + "    Java\\n    SQL\\n".stripIndent());

        // Copying Characters into an Array
        char[] destination = new char[4];
        "Java".getChars(0, 4, destination, 0);
        System.out.println("getChars() : " + Arrays.toString(destination));
    }
}
