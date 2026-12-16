// Topic - 7 : StringBuffer

/*
 * STRINGBUFFER
 *
 * StringBuffer stores mutable character sequences.
 * Its methods are synchronized, making it suitable for shared mutable text.
 */

public class StringBufferDemo {
    public static void main(String[] args) {
        StringBuffer text = new StringBuffer("Java");

        // Adding and Inserting Text
        text.append(" Programming");
        text.insert(4, " Language");
        System.out.println("After Insert : " + text);

        // Replacing and Deleting Text
        text.replace(0, 4, "Core");
        text.delete(0, 5);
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
        text.ensureCapacity(50);
        System.out.println("After ensureCapacity() : " + text.capacity());
        text.setLength(4);
        System.out.println("After setLength() : " + text);

        // Updating a Character
        text.setCharAt(0, 'J');
        System.out.println("After setCharAt() : " + text);
    }
}
