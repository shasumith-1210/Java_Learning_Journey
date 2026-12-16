// Topic - 13 : Abstract Classes

/*
 * ABSTRACT CLASSES
 *
 * An abstract class cannot be instantiated directly.
 * It can define constructors, fields, concrete methods, and abstract methods.
 */

abstract class EmployeeRole {
    String employeeName;

    EmployeeRole(String employeeName) {
        this.employeeName = employeeName;
    }

    abstract double calculatePay();

    void displayName() {
        System.out.println("Employee : " + employeeName);
    }
}

class FullTimeEmployee extends EmployeeRole {
    double monthlySalary;

    FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculatePay() {
        return monthlySalary;
    }
}

public class AbstractClasses {
    public static void main(String[] args) {
        // Implementing an Abstract Class
        EmployeeRole employee = new FullTimeEmployee("Riya", 55000);
        employee.displayName();
        System.out.println("Monthly Pay : Rs. " + employee.calculatePay());
    }
}
