// Topic - 6 : Undo and Redo System

/*
 * UNDO AND REDO SYSTEM
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class UndoRedoSystem {
    public static void main(String[] args) {
        LinkedList<String> undo = new LinkedList<>();
        LinkedList<String> redo = new LinkedList<>();
        undo.push("Typed title");
        undo.push("Added paragraph");
        undo.push("Changed font");
        redo.push(undo.pop());
        System.out.println("Undo: " + redo.peek());
        undo.push(redo.pop());
        System.out.println("Redo restored. History: " + undo);
    }
}
