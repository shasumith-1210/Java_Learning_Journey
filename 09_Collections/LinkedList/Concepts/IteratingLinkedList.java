// Topic - 8 : Iterating LinkedList

/*
 * ITERATING LINKEDLIST
 *
 * Traverse using loops, Iterator, and ListIterator.
 */

import java.util.*;

public class IteratingLinkedList {
    public static void main(String[] args) {
        LinkedList<String> tools = new LinkedList<>(Arrays.asList("Git", "Docker", "Linux"));
        for (String tool : tools) 
            System.out.println(tool);
        Iterator<String> iterator = tools.iterator();
        while (iterator.hasNext()) 
            System.out.println(iterator.next());
        ListIterator<String> listIterator = tools.listIterator();
        while (listIterator.hasNext()) 
            System.out.println("Next: " + listIterator.next());
        while (listIterator.hasPrevious()) 
            System.out.println("Previous: " + listIterator.previous());
    }
}
