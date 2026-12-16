// Topic - 12 : Character Class Methods

/*
 * CHARACTER CLASS METHODS
 *
 * The Character class provides static methods to inspect and
 * convert individual characters.
 */

import java.util.Arrays;

public class CharacterMethodsDemo {
    public static void main(String[] args) {
        char letter = 'A';
        char digit = '7';
        char space = ' ';

        // Character Classification Methods
        System.out.println("isLetter() : " + Character.isLetter(letter));
        System.out.println("isDigit() : " + Character.isDigit(digit));
        System.out.println("isLetterOrDigit() : " + Character.isLetterOrDigit(letter));
        System.out.println("isWhitespace() : " + Character.isWhitespace(space));
        System.out.println("isUpperCase() : " + Character.isUpperCase(letter));
        System.out.println("isLowerCase() : " + Character.isLowerCase('a'));
        System.out.println("isAlphabetic() : " + Character.isAlphabetic(letter));
        System.out.println("isDefined() : " + Character.isDefined(letter));
        System.out.println("isMirrored() : " + Character.isMirrored('('));

        // Character Conversion Methods
        System.out.println("toLowerCase() : " + Character.toLowerCase(letter));
        System.out.println("toUpperCase() : " + Character.toUpperCase('a'));
        System.out.println("toTitleCase() : " + Character.toTitleCase('b'));

        // Numeric Character Methods
        System.out.println("getNumericValue() : " + Character.getNumericValue('9'));
        System.out.println("digit() : " + Character.digit('A', 16));
        System.out.println("forDigit() : " + Character.forDigit(10, 16));

        // Character and Code Point Information
        System.out.println("charCount() : " + Character.charCount(0x1F600));
        System.out.println("toChars() : " + Arrays.toString(Character.toChars(0x1F600)));
        System.out.println("isSupplementaryCodePoint() : " + Character.isSupplementaryCodePoint(0x1F600));
    }
}
