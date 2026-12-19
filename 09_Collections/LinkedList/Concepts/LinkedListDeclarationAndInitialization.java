// Topic - 2 : LinkedList Declaration and Initialization

/*
 * LINKEDLIST DECLARATION AND INITIALIZATION
 *
 * Create and initialize LinkedLists.
 */

import java.util.*;

public class LinkedListDeclarationAndInitialization {
    public static void main(String[] args) {
        LinkedList<Integer> numbers = new LinkedList<>();
        LinkedList<String> names = new LinkedList<>(Arrays.asList("Aarav", "Diya", "Kabir"));
        numbers.add(10);
        numbers.add(20);
        System.out.println(numbers);
        System.out.println(names);
    }
}
