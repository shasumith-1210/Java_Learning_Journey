// Topic - 9 : Method Overloading

/*
 * METHOD OVERLOADING
 *
 * Method overloading allows methods to share a name
 * while having different parameter lists.
 */

class Calculator {
    int add(int first, int second) {
        return first + second;
    }

    double add(double first, double second) {
        return first + second;
    }

    int add(int first, int second, int third) {
        return first + second + third;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        // Calling Overloaded Methods
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(10, 20));
        System.out.println(calculator.add(10.5, 20.5));
        System.out.println(calculator.add(10, 20, 30));
    }
}
