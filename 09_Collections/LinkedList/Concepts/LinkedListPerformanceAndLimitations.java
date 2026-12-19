// Topic - 12 : LinkedList Performance and Limitations

/*
 * LINKEDLIST PERFORMANCE AND LIMITATIONS
 *
 * Observe end operations and iterator-based removal.
 */

import java.util.*;

public class LinkedListPerformanceAndLimitations {
    public static void main(String[] args) {
        LinkedList<Integer> values = new LinkedList<>();
        values.addFirst(20);
        values.addFirst(10);
        values.addLast(30);
        values.addLast(40);
        ListIterator<Integer> iterator = values.listIterator();
        while (iterator.hasNext()) {
            if (iterator.next() == 30) iterator.remove();
        }
        System.out.println(values);
        System.out.println("Indexed access requires traversal: " + values.get(1));
        System.out.println("LinkedList stores extra node references.");
    }
}
