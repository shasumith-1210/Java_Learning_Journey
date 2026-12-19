// Topic - 2 : Browser History Manager

/*
 * BROWSER HISTORY MANAGER
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class BrowserHistoryManager {
    public static void main(String[] args) {
        LinkedList<String> history = new LinkedList<>(Arrays.asList("example.com", "github.com", "openai.com"));
        int current = history.size() - 1;
        System.out.println("Current: " + history.get(current));
        System.out.println("Back: " + history.get(--current));
        System.out.println("Forward: " + history.get(++current));
    }
}
