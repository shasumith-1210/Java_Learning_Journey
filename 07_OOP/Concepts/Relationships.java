// Topic - 17 : Association, Aggregation, and Composition

/*
 * OBJECT RELATIONSHIPS
 *
 * Association represents a general relationship between objects.
 * Aggregation is a weak whole-part relationship.
 * Composition is a strong whole-part relationship with owned lifecycle.
 */

import java.util.ArrayList;
import java.util.List;

class Instructor {
    String name;

    Instructor(String name) {
        this.name = name;
    }
}

class Department {
    String name;
    List<Instructor> instructors;

    Department(String name, List<Instructor> instructors) {
        this.name = name;
        this.instructors = instructors;
    }
}

class House {
    private Room room;

    House() {
        room = new Room("Living Room");
    }

    void showRoom() {
        System.out.println(room.name);
    }

    private static class Room {
        String name;

        Room(String name) {
            this.name = name;
        }
    }
}

public class Relationships {
    public static void main(String[] args) {
        // Association: Objects Interact
        Instructor instructor = new Instructor("Dr. Rao");
        System.out.println("Instructor : " + instructor.name);

        // Aggregation: Department Uses Independently Created Instructors
        List<Instructor> faculty = new ArrayList<>();
        faculty.add(instructor);
        faculty.add(new Instructor("Prof. Shah"));
        Department department = new Department("Computer Science", faculty);
        System.out.println("Department : " + department.name);
        System.out.println("Faculty Count : " + department.instructors.size());

        // Composition: House Creates and Owns Its Room
        House house = new House();
        house.showRoom();
    }
}
