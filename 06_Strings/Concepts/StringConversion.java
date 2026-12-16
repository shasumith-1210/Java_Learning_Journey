// Topic - 10 : String Conversion

/*
 * STRING CONVERSION
 *
 * Java provides methods to convert primitive values, arrays,
 * and other objects into Strings and back.
 */

import java.util.Arrays;

public class StringConversion {
    public static void main(String[] args) {
        // Primitive Values to String
        String numberText = String.valueOf(125);
        String decimalText = String.valueOf(45.75);
        String booleanText = String.valueOf(true);

        System.out.println(numberText);
        System.out.println(decimalText);
        System.out.println(booleanText);

        // String to Primitive Values
        int number = Integer.parseInt("250");
        double price = Double.parseDouble("99.50");
        boolean active = Boolean.parseBoolean("true");

        System.out.println(number + 10);
        System.out.println(price);
        System.out.println(active);

        // String and Character Array Conversion
        char[] characters = "Java".toCharArray();
        String rebuilt = new String(characters);

        System.out.println(Arrays.toString(characters));
        System.out.println(rebuilt);
    }
}
