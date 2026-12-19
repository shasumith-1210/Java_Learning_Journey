// Topic - 8 : Printer Job Queue

/*
 * PRINTER JOB QUEUE
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class PrinterJobQueue {
    public static void main(String[] args) {
        Queue<String> jobs = new LinkedList<>();
        jobs.offer("Assignment.pdf");
        jobs.offer("Report.docx");
        jobs.offer("Notes.pdf");
        while (!jobs.isEmpty()) 
            System.out.println("Printing: " + jobs.poll());
    }
}
