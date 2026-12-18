// Topic - 13 : SubList and Bulk Operations

/*
 * SUBLIST AND BULK OPERATIONS
 *
 * Demonstrates subList(), containsAll(), retainAll(), and removeAll().
 * A subList is a backed view of the original list.
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubListAndBulkOperations {
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>(
                Arrays.asList("Java", "DBMS", "OS", "Networks", "AI"));

        // Creating a View
        List<String> selected = subjects.subList(1, 4);
        System.out.println("Selected subjects: " + selected);

        // Bulk Operations
        System.out.println("Contains all: " +
                subjects.containsAll(Arrays.asList("Java", "AI")));

        subjects.removeAll(Arrays.asList("OS", "Networks"));
        System.out.println("After removeAll(): " + subjects);

        subjects.retainAll(Arrays.asList("Java", "AI"));
        System.out.println("After retainAll(): " + subjects);
    }
}
