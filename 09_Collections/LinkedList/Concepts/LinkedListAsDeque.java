// Topic - 10 : LinkedList as Deque

/*
 * LINKEDLIST AS DEQUE
 *
 * Insert and remove elements from both ends.
 */

import java.util.*;

public class LinkedListAsDeque {
    public static void main(String[] args) {
        Deque<String> pages = new LinkedList<>();
        pages.addFirst("Login");
        pages.addLast("Products");
        pages.addLast("Cart");
        System.out.println(pages);
        System.out.println("Front: " + pages.removeFirst());
        System.out.println("Back: " + pages.removeLast());
        System.out.println(pages);
    }
}
