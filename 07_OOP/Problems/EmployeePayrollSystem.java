// Topic - 3 : Employee Payroll System

/*
 * EMPLOYEE PAYROLL SYSTEM
 *
 * This program demonstrates inheritance and method overriding
 * by calculating pay for different employee types.
 */

abstract class PayrollEmployee {
    String name;

    PayrollEmployee(String name) {
        this.name = name;
    }

    abstract double calculateSalary();
}

class SalariedEmployee extends PayrollEmployee {
    double monthlySalary;

    SalariedEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

class HourlyEmployee extends PayrollEmployee {
    int hours;
    double hourlyRate;

    HourlyEmployee(String name, int hours, double hourlyRate) {
        super(name);
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hours * hourlyRate;
    }
}

public class EmployeePayrollSystem {
    public static void main(String[] args) {
        // Runtime Polymorphism
        PayrollEmployee[] employees = {
            new SalariedEmployee("Meera", 60000),
            new HourlyEmployee("Aarav", 160, 350)
        };

        for (PayrollEmployee employee : employees) {
            System.out.println(employee.name + " Pay : Rs. " + employee.calculateSalary());
        }
    }
}
