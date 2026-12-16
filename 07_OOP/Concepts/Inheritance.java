// Topic - 7 : Inheritance

/*
 * INHERITANCE
 *
 * Inheritance allows a class to acquire accessible fields and methods
 * from another class using the extends keyword.
 */

class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    void drive() {
        System.out.println("Car is moving");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        // Using Inherited and Own Methods
        Car car = new Car();
        car.start();
        car.drive();
    }
}
