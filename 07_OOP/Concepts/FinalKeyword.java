// Topic - 16 : final Keyword

/*
 * FINAL KEYWORD
 *
 * final can prevent reassignment of variables, overriding of methods,
 * and inheritance of classes.
 */

class Report {
    final String reportType = "Annual Report";

    final void printReport() {
        System.out.println("Generating " + reportType);
    }
}

public class FinalKeyword {
    public static void main(String[] args) {
        // Using a Final Field and Method
        Report report = new Report();
        report.printReport();

        // A final local variable cannot be reassigned.
        final int maximumAttempts = 3;
        System.out.println("Maximum Attempts : " + maximumAttempts);
    }
}
