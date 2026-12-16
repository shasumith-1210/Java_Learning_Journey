// Topic - 6 : Encapsulation

/*
 * ENCAPSULATION
 *
 * Encapsulation bundles data and methods inside a class.
 * Private fields are accessed through controlled public methods.
 */

class StudentProfile {
    private String name;
    private int age;

    void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    void setAge(int age) {
        if (age >= 5 && age <= 100) {
            this.age = age;
        }
    }

    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        // Updating Data through Setters
        StudentProfile student = new StudentProfile();
        student.setName("Aarav");
        student.setAge(20);

        // Reading Data through Getters
        System.out.println("Name : " + student.getName());
        System.out.println("Age : " + student.getAge());
    }
}
