// Topic - 7 : Recently Viewed Items

/*
 * RECENTLY VIEWED ITEMS
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class RecentlyViewedItems {
    public static void main(String[] args) {
        LinkedList<String> recent = new LinkedList<>();
        String[] viewed = {"Laptop", "Phone", "Tablet", "Phone", "Camera"};
        for (String item : viewed) {
            recent.remove(item);
            recent.addFirst(item);
            if (recent.size() > 3) recent.removeLast();
        }
        System.out.println("Recently viewed: " + recent);
    }
}
