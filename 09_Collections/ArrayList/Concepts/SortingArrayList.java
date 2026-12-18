// Topic - 11 : Sorting ArrayList

/*
 * SORTING ARRAYLIST
 *
 * Sort elements using Collections.sort() and a Comparator.
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class SortingArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(72, 95, 68, 88));

        // Natural Order
        Collections.sort(scores);
        System.out.println("Ascending: " + scores);

        // Reverse Order
        Collections.sort(scores, Comparator.reverseOrder());
        System.out.println("Descending: " + scores);

        ArrayList<String> names = new ArrayList<>(Arrays.asList("Riya", "Aarav", "Kabir"));
        names.sort(Comparator.naturalOrder());
        System.out.println("Names: " + names);
    }
}
