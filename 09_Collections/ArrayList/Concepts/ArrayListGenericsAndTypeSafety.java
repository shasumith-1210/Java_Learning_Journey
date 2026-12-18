// Topic - 14 : ArrayList Generics and Type Safety

/*
 * ARRAYLIST GENERICS AND TYPE SAFETY
 *
 * Generics restrict the type of elements stored in a collection.
 * This provides compile-time type checking and avoids manual casting.
 */

import java.util.ArrayList;

public class ArrayListGenericsAndTypeSafety {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Aarav");
        names.add("Diya");

        // Retrieving Without Casting
        String firstName = names.get(0);
        System.out.println("First name: " + firstName);

        // Raw types should be avoided because they bypass generic type checking.
        ArrayList rawList = new ArrayList();
        rawList.add("Java");
        rawList.add(100);

        System.out.println("Generic list: " + names);
        System.out.println("Raw list (avoid in practice): " + rawList);
    }
}
