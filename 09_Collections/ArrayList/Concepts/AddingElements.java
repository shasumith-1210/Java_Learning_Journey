// Topic - 3 : Adding Elements

/*
 * ADDING ELEMENTS
 *
 * Demonstrates add(), indexed add(), and addAll() methods.
 */

import java.util.ArrayList;
import java.util.Arrays;

public class AddingElements {
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>();

        // Adding Elements
        subjects.add("Mathematics");
        subjects.add("Physics");
        subjects.add("Chemistry");
        subjects.add(1, "Computer Science");

        // Adding Multiple Elements
        subjects.addAll(Arrays.asList("English", "Electronics"));

        System.out.println("Subjects: " + subjects);
    }
}
