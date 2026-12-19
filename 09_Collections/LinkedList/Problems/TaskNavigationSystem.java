// Topic - 4 : Task Navigation System

/*
 * TASK NAVIGATION SYSTEM
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class TaskNavigationSystem {
    public static void main(String[] args) {
        Deque<String> tasks = new LinkedList<>();
        tasks.addLast("Complete assignment");
        tasks.addLast("Revise Java");
        tasks.addFirst("Attend lecture");
        System.out.println("Tasks: " + tasks);
        System.out.println("Processing: " + tasks.removeFirst());
        System.out.println("Remaining: " + tasks);
    }
}
