// Topic - 15 : Static Members

/*
 * STATIC MEMBERS
 *
 * Static fields and methods belong to the class rather than individual objects.
 * A static member can be accessed using the class name.
 */

class VisitorCounter {
    static int totalVisitors = 0;
    String visitorName;

    VisitorCounter(String visitorName) {
        this.visitorName = visitorName;
        totalVisitors++;
    }

    static void displayTotal() {
        System.out.println("Total Visitors : " + totalVisitors);
    }
}

public class StaticMembers {
    public static void main(String[] args) {
        // Creating Multiple Objects
        new VisitorCounter("Aarav");
        new VisitorCounter("Meera");
        new VisitorCounter("Riya");

        // Accessing Class-Level Members
        VisitorCounter.displayTotal();
    }
}
