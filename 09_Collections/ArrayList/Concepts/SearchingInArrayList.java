// Topic - 7 : Searching in ArrayList

/*
 * SEARCHING IN ARRAYLIST
 *
 * Demonstrates contains(), indexOf(), and lastIndexOf().
 */

import java.util.ArrayList;
import java.util.Arrays;

public class SearchingInArrayList {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Aarav", "Diya", "Kabir", "Diya"));

        System.out.println("Contains Diya: " + names.contains("Diya"));
        System.out.println("First index of Diya: " + names.indexOf("Diya"));
        System.out.println("Last index of Diya: " + names.lastIndexOf("Diya"));
        System.out.println("Index of Riya: " + names.indexOf("Riya"));
    }
}
