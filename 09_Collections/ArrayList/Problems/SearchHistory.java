// Topic - 10 : Search History

/*
 * SEARCH HISTORY
 *
 * Maintain recent searches, avoid consecutive duplicates, and display
 * the latest searches first.
 */

import java.util.ArrayList;
import java.util.Collections;

public class SearchHistory {
    public static void main(String[] args) {
        ArrayList<String> history = new ArrayList<>();
        String[] searches = {"Java ArrayList", "Git commands", "Java ArrayList",
                "Docker basics", "SQL joins"};

        for (String search : searches) {
            if (history.isEmpty() || !history.get(history.size() - 1).equals(search)) {
                history.add(search);
            }
        }

        Collections.reverse(history);
        System.out.println("Recent searches:");
        for (String search : history) {
            System.out.println("- " + search);
        }
    }
}
