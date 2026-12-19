// Topic - 6 : Removing Elements

/*
 * REMOVING ELEMENTS
 *
 * Remove elements by value, index, and from either end.
 */

import java.util.*;

public class RemovingElements {
    public static void main(String[] args) {
        LinkedList<String> items = new LinkedList<>(Arrays.asList("Pen", "Book", "Pencil", "Eraser"));
        items.remove("Book");
        items.remove(1);
        items.removeFirst();
        System.out.println(items);
        items.clear();
        System.out.println(items);
    }
}
