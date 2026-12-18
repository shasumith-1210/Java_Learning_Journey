// Topic - 9 : ArrayList with Wrapper Classes

/*
 * ARRAYLIST WITH WRAPPER CLASSES
 *
 * Collections store objects, so wrapper classes are used for primitive values.
 * Java automatically performs autoboxing and unboxing.
 */

import java.util.ArrayList;

public class ArrayListWithWrapperClasses {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();

        // Autoboxing
        marks.add(85);
        marks.add(92);
        marks.add(78);

        // Unboxing
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }

        System.out.println("Marks: " + marks);
        System.out.println("Total: " + total);
        System.out.println("Average: " + (double) total / marks.size());
    }
}
