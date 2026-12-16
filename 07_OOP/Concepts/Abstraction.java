// Topic - 12 : Abstraction

/*
 * ABSTRACTION
 *
 * Abstraction exposes essential operations while hiding implementation details.
 * Abstract classes can contain both abstract and concrete methods.
 */

abstract class Appliance {
    abstract void operate();

    void plugIn() {
        System.out.println("Appliance connected to power");
    }
}

class WashingMachine extends Appliance {
    @Override
    void operate() {
        System.out.println("Washing clothes");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        // Using an Abstract Class Reference
        Appliance appliance = new WashingMachine();
        appliance.plugIn();
        appliance.operate();
    }
}
