// Topic - 10 : Delivery Route Manager

/*
 * DELIVERY ROUTE MANAGER
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class DeliveryRouteManager {
    public static void main(String[] args) {
        LinkedList<String> stops = new LinkedList<>(Arrays.asList("Warehouse", "Stop A", "Stop C", "Return"));
        stops.add(2, "Stop B");
        stops.remove("Stop C");
        for (int i = 0; i < stops.size(); i++) 
            System.out.println((i + 1) + ". " + stops.get(i));
    }
}
