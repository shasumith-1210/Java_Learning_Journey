// Topic - 1 : Classes and Objects

/*
 * CLASSES AND OBJECTS
 *
 * A class is a blueprint that defines data and behaviour.
 * An object is an instance of a class.
 */

class Student {
    String name;
    int rollNumber;

    void displayDetails() {
        System.out.println("Name : " + name);
        System.out.println("Roll Number : " + rollNumber);
    }
}

public class ClassAndObject {
    public static void main(String[] args) {
        // Creating Objects
        Student studentOne = new Student();
        Student studentTwo = new Student();

        // Assigning Object Data
        studentOne.name = "Aarav";
        studentOne.rollNumber = 101;
        studentTwo.name = "Meera";
        studentTwo.rollNumber = 102;

        // Calling Object Methods
        studentOne.displayDetails();
        studentTwo.displayDetails();
    }
}
