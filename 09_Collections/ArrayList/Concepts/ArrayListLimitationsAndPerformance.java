// Topic - 15 : ArrayList Limitations and Performance

/*
 * ARRAYLIST LIMITATIONS AND PERFORMANCE
 *
 * ArrayList provides fast index-based access, while insertion or removal
 * in the middle may require shifting elements.
 */

import java.util.ArrayList;

public class ArrayListLimitationsAndPerformance {
    public static void main(String[] args) {
        ArrayList<Integer> values = new ArrayList<>();

        // Adding Elements
        for (int i = 1; i <= 5; i++) {
            values.add(i * 10);
        }

        // Fast Index-Based Access
        System.out.println("Element at index 2: " + values.get(2));

        // Middle Insertion
        values.add(2, 25);
        System.out.println("After middle insertion: " + values);

        // Middle Removal
        values.remove(1);
        System.out.println("After middle removal: " + values);

        System.out.println("ArrayList is not synchronized by default.");
        System.out.println("Use a suitable concurrent or synchronized collection when needed.");
    }
}
