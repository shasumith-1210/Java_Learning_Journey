// Topic - 3 : String Immutability

/*
 * STRING IMMUTABILITY
 *
 * String objects cannot be changed after creation.
 * Operations such as replace() create and return a new String.
 */

public class StringImmutability {
    public static void main(String[] args) {
        String course = "Java";

        // Creating a Modified String
        String updatedCourse = course.concat(" Programming");

        System.out.println("Original : " + course);
        System.out.println("Updated : " + updatedCourse);

        // Reassigning the Reference
        course = course.toUpperCase();
        System.out.println("After Reassignment : " + course);
    }
}
