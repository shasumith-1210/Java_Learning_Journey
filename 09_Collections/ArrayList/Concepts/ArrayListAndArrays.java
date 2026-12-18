// Topic - 10 : ArrayList and Arrays

/*
 * ARRAYLIST AND ARRAYS
 *
 * Demonstrates converting an array into an ArrayList and an ArrayList into an array.
 */

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListAndArrays {
    public static void main(String[] args) {
        String[] subjects = {"Java", "DBMS", "Operating Systems"};

        // Array to ArrayList
        ArrayList<String> subjectList = new ArrayList<>(Arrays.asList(subjects));
        subjectList.add("Computer Networks");

        // ArrayList to Array
        String[] updatedSubjects = subjectList.toArray(new String[0]);

        System.out.println("ArrayList: " + subjectList);
        System.out.println("Array: " + Arrays.toString(updatedSubjects));
    }
}
