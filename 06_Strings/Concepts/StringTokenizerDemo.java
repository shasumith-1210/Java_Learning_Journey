// Topic - 11 : StringTokenizer

/*
 * STRING TOKENIZER
 *
 * StringTokenizer divides text into smaller parts called tokens.
 * It is a legacy utility; split() is often preferred in modern code.
 */

import java.util.StringTokenizer;

public class StringTokenizerDemo {
    public static void main(String[] args) {
        String record = "Aarav,20,Computer Science,Mumbai";

        // Creating a Tokenizer and Counting Tokens
        StringTokenizer tokenizer = new StringTokenizer(record, ",");
        System.out.println("Token Count : " + tokenizer.countTokens());

        // Reading Tokens
        while (tokenizer.hasMoreTokens()) {
            System.out.println(tokenizer.nextToken());
        }

        // Using Multiple Delimiters
        StringTokenizer multiple = new StringTokenizer("Java,SQL;Python|C++", ",;|");
        while (multiple.hasMoreTokens()) {
            System.out.println("Token : " + multiple.nextToken());
        }

        // Keeping Delimiters as Tokens
        StringTokenizer keepDelimiters = new StringTokenizer("A-B-C", "-", true);
        while (keepDelimiters.hasMoreTokens()) {
            System.out.println("Token or Delimiter : " + keepDelimiters.nextToken());
        }

        // Enumeration-Compatible Methods
        StringTokenizer methods = new StringTokenizer("red green blue");
        System.out.println("hasMoreElements() : " + methods.hasMoreElements());
        System.out.println("nextElement() : " + methods.nextElement());
        System.out.println("nextToken() : " + methods.nextToken());

        // Changing the Delimiter for the Next Token
        StringTokenizer changingDelimiter = new StringTokenizer("one,two three");
        System.out.println(changingDelimiter.nextToken(","));
        System.out.println(changingDelimiter.nextToken(" "));
    }
}
