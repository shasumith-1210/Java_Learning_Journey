// Topic - 9 : LinkedList as Queue

/*
 * LINKEDLIST AS QUEUE
 *
 * Use FIFO queue operations through the Queue interface.
 */

import java.util.*;

public class LinkedListAsQueue {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.offer("Customer 1");
        queue.offer("Customer 2");
        queue.offer("Customer 3");
        while (!queue.isEmpty()) 
            System.out.println("Serving: " + queue.poll());
    }
}
