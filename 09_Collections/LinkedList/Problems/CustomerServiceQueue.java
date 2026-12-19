// Topic - 5 : Customer Service Queue

/*
 * CUSTOMER SERVICE QUEUE
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class CustomerServiceQueue {
    public static void main(String[] args) {
        Queue<String> customers = new LinkedList<>();
        customers.offer("Aarav");
        customers.offer("Diya");
        customers.offer("Kabir");
        while (!customers.isEmpty()) System.out.println("Serving: " + customers.poll());
    }
}
