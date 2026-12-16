// Topic - 8 : super Keyword

/*
 * SUPER KEYWORD
 *
 * The super keyword refers to the immediate parent class.
 * It can access parent constructors, methods, and accessible fields.
 */

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void introduce() {
        System.out.println("Person : " + name);
    }
}

class Teacher extends Person {
    String subject;

    Teacher(String name, String subject) {
        // Calling the Parent Constructor
        super(name);
        this.subject = subject;
    }

    @Override
    void introduce() {
        // Calling the Parent Method
        super.introduce();
        System.out.println("Subject : " + subject);
    }
}

public class SuperKeyword {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Ms. Sharma", "Computer Science");
        teacher.introduce();
    }
}
