// Topic - 3 : Train Coach Manager

/*
 * TRAIN COACH MANAGER
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class TrainCoachManager {
    public static void main(String[] args) {
        LinkedList<String> coaches = new LinkedList<>(Arrays.asList("Coach B", "Coach C"));
        coaches.addFirst("Engine");
        coaches.addLast("Coach D");
        coaches.add(2, "Coach A");
        coaches.removeLast();
        System.out.println("Train formation: " + coaches);
    }
}
