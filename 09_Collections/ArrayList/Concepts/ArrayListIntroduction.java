// Topic - 1 : ArrayList Introduction

/*
 * ARRAYLIST INTRODUCTION
 *
 * ArrayList is a resizable array implementation of the List interface.
 * It stores elements in insertion order and allows duplicate values.
 */

import java.util.ArrayList;

public class ArrayListIntroduction {
    public static void main(String[] args) {
        ArrayList<String> languages = new ArrayList<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("C++");
        languages.add("Java");

        System.out.println("Languages: " + languages);
        System.out.println("First language: " + languages.get(0));
        System.out.println("Number of elements: " + languages.size());
    }
}
