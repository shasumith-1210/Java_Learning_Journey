// Topic - 7 : First and Last Element Operations

/*
 * FIRST AND LAST ELEMENT OPERATIONS
 *
 * Explore get, peek, and poll operations.
 */

import java.util.*;

public class FirstAndLastElementOperations {
    public static void main(String[] args) {
        LinkedList<Integer> values = new LinkedList<>(Arrays.asList(10, 20, 30));
        System.out.println(values.getFirst());
        System.out.println(values.getLast());
        System.out.println(values.peekFirst());
        System.out.println(values.peekLast());
        System.out.println(values.pollFirst());
        System.out.println(values.pollLast());
        System.out.println(values);
    }
}
