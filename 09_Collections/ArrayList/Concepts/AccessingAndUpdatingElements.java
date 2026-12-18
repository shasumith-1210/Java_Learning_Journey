// Topic - 4 : Accessing and Updating Elements

/*
 * ACCESSING AND UPDATING ELEMENTS
 *
 * Use get() to access an element and set() to replace an element.
 */

import java.util.ArrayList;
import java.util.Arrays;

public class AccessingAndUpdatingElements {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>(Arrays.asList("Mumbai", "Pune", "Nashik"));

        // Accessing Elements
        System.out.println("First city: " + cities.get(0));

        // Updating Elements
        cities.set(1, "Nagpur");

        System.out.println("Updated cities: " + cities);
    }
}
