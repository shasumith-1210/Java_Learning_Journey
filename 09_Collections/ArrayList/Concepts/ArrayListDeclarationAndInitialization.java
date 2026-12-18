// Topic - 2 : ArrayList Declaration and Initialization

/*
 * ARRAYLIST DECLARATION AND INITIALIZATION
 *
 * Demonstrates different ways to create and initialize an ArrayList.
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListDeclarationAndInitialization {
    public static void main(String[] args) {
        ArrayList<String> emptyList = new ArrayList<>();
        ArrayList<Integer> numbers = new ArrayList<>(10);
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Aarav", "Diya", "Kabir"));
        List<String> fixedSource = Arrays.asList("Red", "Green", "Blue");
        ArrayList<String> colors = new ArrayList<>(fixedSource);

        emptyList.add("First element");
        numbers.add(10);

        System.out.println("Empty list after adding: " + emptyList);
        System.out.println("Numbers: " + numbers);
        System.out.println("Names: " + names);
        System.out.println("Colors: " + colors);
    }
}
