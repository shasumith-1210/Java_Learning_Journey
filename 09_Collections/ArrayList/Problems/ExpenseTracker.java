// Topic - 6 : Expense Tracker

/*
 * EXPENSE TRACKER
 *
 * Store daily expenses and calculate total, average, and maximum expense.
 */

import java.util.ArrayList;
import java.util.Collections;

public class ExpenseTracker {
    public static void main(String[] args) {
        ArrayList<Double> expenses = new ArrayList<>();
        expenses.add(120.50);
        expenses.add(250.00);
        expenses.add(75.25);
        expenses.add(180.00);

        double total = 0;
        for (double expense : expenses) total += expense;

        System.out.println("Expenses: " + expenses);
        System.out.printf("Total: Rs. %.2f%n", total);
        System.out.printf("Average: Rs. %.2f%n", total / expenses.size());
        System.out.printf("Highest: Rs. %.2f%n", Collections.max(expenses));
    }
}
