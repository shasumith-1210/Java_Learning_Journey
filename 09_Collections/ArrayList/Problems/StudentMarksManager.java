// Topic - 2 : Student Marks Manager

/*
 * STUDENT MARKS MANAGER
 *
 * Store marks in an ArrayList and calculate total, average, highest, and lowest.
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentMarksManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marks = new ArrayList<>();

        System.out.print("Enter number of subjects: ");
        int count = sc.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            int mark = sc.nextInt();
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid marks. Enter a value from 0 to 100.");
                i--;
            } else {
                marks.add(mark);
            }
        }

        int total = 0;
        for (int mark : marks) total += mark;

        System.out.println("Marks: " + marks);
        System.out.println("Total: " + total);
        System.out.println("Average: " + (double) total / marks.size());
        System.out.println("Highest: " + Collections.max(marks));
        System.out.println("Lowest: " + Collections.min(marks));
        sc.close();
    }
}
