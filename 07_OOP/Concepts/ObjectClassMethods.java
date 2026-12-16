// Topic - 19 : Object Class Methods

/*
 * OBJECT CLASS METHODS
 *
 * Object is the root class of Java's class hierarchy.
 * Classes inherit methods such as toString(), equals(), and hashCode().
 */

class Book {
    private String title;

    Book(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "'}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Book)) {
            return false;
        }
        Book book = (Book) other;
        return title.equals(book.title);
    }

    @Override
    public int hashCode() {
        return title.hashCode();
    }
}

public class ObjectClassMethods {
    public static void main(String[] args) {
        // Using Common Object Methods
        Book first = new Book("Clean Code");
        Book second = new Book("Clean Code");

        System.out.println("toString() : " + first);
        System.out.println("equals() : " + first.equals(second));
        System.out.println("hashCode() : " + first.hashCode());
    }
}
