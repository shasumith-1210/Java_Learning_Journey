// Topic - 7 : Task Manager

/*
 * TASK MANAGER
 *
 * Maintain a list of tasks and mark a task as completed by removing it
 * from the pending task list.
 */

import java.util.ArrayList;

public class TaskManager {
    public static void main(String[] args) {
        ArrayList<String> pendingTasks = new ArrayList<>();
        pendingTasks.add("Complete Java practice");
        pendingTasks.add("Revise SQL");
        pendingTasks.add("Read about Docker");

        System.out.println("Pending tasks: " + pendingTasks);

        String completedTask = "Revise SQL";
        if (pendingTasks.remove(completedTask)) {
            System.out.println("Completed: " + completedTask);
        } else {
            System.out.println("Task not found.");
        }

        System.out.println("Remaining tasks: " + pendingTasks);
    }
}
