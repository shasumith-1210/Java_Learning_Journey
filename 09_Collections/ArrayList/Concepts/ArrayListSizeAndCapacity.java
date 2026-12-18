// Topic - 6 : ArrayList Size and Capacity

/*
 * ARRAYLIST SIZE AND CAPACITY
 *
 * size() returns the number of stored elements.
 * ArrayList manages its internal capacity automatically; it is not directly exposed.
 */

import java.util.ArrayList;

public class ArrayListSizeAndCapacity {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(20);

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Current size: " + numbers.size());
        System.out.println("Elements: " + numbers);

        numbers.ensureCapacity(50);
        System.out.println("Size after ensureCapacity(): " + numbers.size());

        numbers.trimToSize();
        System.out.println("Size after trimToSize(): " + numbers.size());
    }
}
