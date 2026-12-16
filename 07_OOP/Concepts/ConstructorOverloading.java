// Topic - 4 : Constructor Overloading

/*
 * CONSTRUCTOR OVERLOADING
 *
 * A class can define multiple constructors with different parameter lists.
 * Java selects the matching constructor when an object is created.
 */

class Employee {
    String name;
    String department;
    double salary;

    Employee() {
        this("Not Assigned", "General", 0);
    }

    Employee(String name) {
        this(name, "General", 0);
    }

    Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println(name + " | " + department + " | Rs. " + salary);
    }
}

public class ConstructorOverloading {
    public static void main(String[] args) {
        // Calling Different Constructors
        Employee first = new Employee();
        Employee second = new Employee("Aarav");
        Employee third = new Employee("Meera", "Engineering", 65000);

        first.display();
        second.display();
        third.display();
    }
}
