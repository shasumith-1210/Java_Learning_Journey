// Topic - 3 : LinkedList Internal Working

/*
 * LINKEDLIST INTERNAL WORKING
 *
 * Illustrate the previous and next references in a doubly linked list.
 */

public class LinkedListInternalWorking {
    static class Node {
        int data;
        Node previous, next;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        first.next = second;
        second.previous = first;
        second.next = third;
        third.previous = second;

        Node current = first;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
        current = third;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.previous;
        }
    }
}
