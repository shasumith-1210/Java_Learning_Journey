// Topic - 8 : Iterating ArrayList

/*
 * ITERATING ARRAYLIST
 *
 * Traverse an ArrayList using for, enhanced for, Iterator, and forEach.
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class IteratingArrayList {
    public static void main(String[] args) {
        ArrayList<String> tools = new ArrayList<>(Arrays.asList("Git", "Docker", "Linux"));

        // Traditional For Loop
        for (int i = 0; i < tools.size(); i++) {
            System.out.println(tools.get(i));
        }

        // Enhanced For Loop
        for (String tool : tools) {
            System.out.println("Tool: " + tool);
        }

        // Iterator
        Iterator<String> iterator = tools.iterator();
        while (iterator.hasNext()) {
            System.out.println("Iterator: " + iterator.next());
        }

        // forEach
        tools.forEach(System.out::println);
    }
}
