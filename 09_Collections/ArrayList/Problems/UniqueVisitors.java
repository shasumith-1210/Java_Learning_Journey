// Topic - 9 : Unique Visitors

/*
 * UNIQUE VISITORS
 *
 * Use an ArrayList to maintain unique visitor names without adding duplicates.
 */

import java.util.ArrayList;

public class UniqueVisitors {
    public static void main(String[] args) {
        ArrayList<String> visitors = new ArrayList<>();
        String[] incoming = {"Aarav", "Diya", "Aarav", "Kabir", "Diya", "Riya"};

        for (String visitor : incoming) {
            if (!visitors.contains(visitor)) {
                visitors.add(visitor);
            }
        }

        System.out.println("Unique visitors: " + visitors);
        System.out.println("Unique visitor count: " + visitors.size());
    }
}
