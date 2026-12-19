// Topic - 9 : Ticket Booking Queue

/*
 * TICKET BOOKING QUEUE
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class TicketBookingQueue {
    public static void main(String[] args) {
        Queue<String> requests = new LinkedList<>();
        requests.offer("Booking #101");
        requests.offer("Booking #102");
        requests.offer("Booking #103");
        while (!requests.isEmpty()) 
            System.out.println("Processing: " + requests.poll());
    }
}
