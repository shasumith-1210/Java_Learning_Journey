// Topic - 12 : ArrayList Utility Methods

/*
 * ARRAYLIST UTILITY METHODS
 *
 * Demonstrates replaceAll(), removeIf(), and Collections utility methods.
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayListUtilityMethods {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 8, 3, 2));

        // Replacing Elements
        numbers.replaceAll(number -> number * 2);

        // Removing Matching Elements
        numbers.removeIf(number -> number < 6);

        // Collections Utility Methods
        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);
        System.out.println("Maximum: " + Collections.max(numbers));
        System.out.println("Minimum: " + Collections.min(numbers));
        System.out.println("Frequency of 16: " + Collections.frequency(numbers, 16));
    }
}
