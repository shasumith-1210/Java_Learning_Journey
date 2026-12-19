// Topic - 5 : Accessing and Updating Elements

/*
 * ACCESSING AND UPDATING ELEMENTS
 *
 * Use get() and set() to access and update elements.
 */

import java.util.*;

public class AccessingAndUpdatingElements {
    public static void main(String[] args) {
        LinkedList<String> subjects = new LinkedList<>(Arrays.asList("Java", "DBMS", "OS"));
        System.out.println(subjects.get(0));
        System.out.println(subjects.getLast());
        subjects.set(1, "Computer Networks");
        System.out.println(subjects);
    }
}
