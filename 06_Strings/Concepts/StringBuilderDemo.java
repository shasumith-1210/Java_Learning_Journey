// Topic - 8 : StringBuilder

/*
 * STRINGBUILDER
 *
 * StringBuilder represents a mutable sequence of characters.
 * It is generally preferred over StringBuffer when synchronization is not required.
 */

public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Java");

        // Adding and Inserting Text
        text.append(" Programming");
        text.insert(4, " Language");
        System.out.println("After Insert : " + text);

        // Replacing and Deleting Text
        text.replace(0, 4, "Core");
        text.delete(0, 5);
        text.deleteCharAt(0);
        System.out.println("After Changes : " + text);

        // Reversing and Reading Text
        text.reverse();
        System.out.println("reverse() : " + text);
        text.reverse();
        System.out.println("charAt() : " + text.charAt(0));
        System.out.println("substring() : " + text.substring(0, 4));

        // Length and Capacity Methods
        System.out.println("length() : " + text.length());
        System.out.println("capacity() : " + text.capacity());
        text.ensureCapacity(60);
        System.out.println("After ensureCapacity() : " + text.capacity());
        text.trimToSize();
        System.out.println("After trimToSize() : " + text.capacity());

        // Updating Characters and Converting to String
        text.setCharAt(0, 'J');
        System.out.println("setCharAt() : " + text);
        System.out.println("toString() : " + text.toString());
    }
}
