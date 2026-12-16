// Topic - 2 : Library Management System

/*
 * LIBRARY MANAGEMENT SYSTEM
 *
 * This program models books and library borrowing behaviour
 * using classes, objects, encapsulation, and methods.
 */

class LibraryBook {
    private String title;
    private boolean borrowed;

    LibraryBook(String title) {
        this.title = title;
    }

    void borrow() {
        if (!borrowed) {
            borrowed = true;
            System.out.println(title + " borrowed successfully");
        } else {
            System.out.println(title + " is already borrowed");
        }
    }

    void returnBook() {
        borrowed = false;
        System.out.println(title + " returned");
    }

    void displayStatus() {
        System.out.println(title + " : " + (borrowed ? "Borrowed" : "Available"));
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        // Managing a Library Book
        LibraryBook book = new LibraryBook("Introduction to Java");
        book.displayStatus();
        book.borrow();
        book.borrow();
        book.returnBook();
        book.displayStatus();
    }
}
