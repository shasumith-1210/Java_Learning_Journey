// Topic - 5 : Removing Elements

/*
 * REMOVING ELEMENTS
 *
 * Demonstrates removing by index, removing by value, and clearing a list.
 */

import java.util.ArrayList;
import java.util.Arrays;

public class RemovingElements {
    public static void main(String[] args) {
        ArrayList<String> items = new ArrayList<>(Arrays.asList("Pen", "Book", "Pencil", "Eraser"));

        // Removing by Index
        items.remove(1);

        // Removing by Value
        items.remove("Eraser");

        System.out.println("After removals: " + items);

        // Clearing the List
        items.clear();
        System.out.println("After clear(): " + items);
    }
}
