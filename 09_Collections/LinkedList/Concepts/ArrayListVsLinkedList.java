// Topic - 11 : ArrayList vs LinkedList

/*
 * ARRAYLIST VS LINKEDLIST
 *
 * Compare basic operations and data structure behavior.
 */

import java.util.*;

public class ArrayListVsLinkedList {
    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        for (int i = 1; i <= 5; i++) {
            arrayList.add(i * 10);
            linkedList.add(i * 10);
        }
        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList: " + linkedList);
        System.out.println("ArrayList index access: " + arrayList.get(3));
        System.out.println("LinkedList index access: " + linkedList.get(3));
    }
}
