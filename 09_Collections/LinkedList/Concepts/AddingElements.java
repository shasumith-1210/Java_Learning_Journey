// Topic - 4 : Adding Elements

/*
 * ADDING ELEMENTS
 *
 * Add elements at the beginning, end, and a specified index.
 */

import java.util.*;

public class AddingElements {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();
        cities.add("Pune");
        cities.add("Nashik");
        cities.addFirst("Mumbai");
        cities.addLast("Nagpur");
        cities.add(2, "Thane");
        System.out.println(cities);
    }
}
