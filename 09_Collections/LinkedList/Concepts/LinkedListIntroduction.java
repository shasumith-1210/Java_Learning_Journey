// Topic - 1 : LinkedList Introduction

/*
 * LINKEDLIST INTRODUCTION
 *
 * Introduce Java LinkedList and its basic operations.
 */

import java.util.*;

public class LinkedListIntroduction {
    public static void main(String[] args) {
        LinkedList<String> items = new LinkedList<>();
        items.add("Java");
        items.add("Python");
        items.add("Java");
        System.out.println(items);
        System.out.println("First: " + items.getFirst());
        System.out.println("Size: " + items.size());
    }
}
