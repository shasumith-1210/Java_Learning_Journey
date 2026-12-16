// Topic - 14 : Interfaces

/*
 * INTERFACES
 *
 * An interface defines a contract that implementing classes agree to follow.
 * A class can implement multiple interfaces.
 */

interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class MultiFunctionPrinter implements Printable, Scannable {
    public void print() {
        System.out.println("Printing document");
    }

    public void scan() {
        System.out.println("Scanning document");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        // Using Interface References
        Printable printer = new MultiFunctionPrinter();
        printer.print();

        Scannable scanner = new MultiFunctionPrinter();
        scanner.scan();
    }
}
