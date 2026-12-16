// Topic - 6 : University Course Registration

/*
 * UNIVERSITY COURSE REGISTRATION
 *
 * This program models students and courses and demonstrates
 * object interaction and association.
 */

import java.util.ArrayList;
import java.util.List;

class Course {
    String code;
    String title;

    Course(String code, String title) {
        this.code = code;
        this.title = title;
    }
}

class Learner {
    String name;
    List<Course> registeredCourses = new ArrayList<>();

    Learner(String name) {
        this.name = name;
    }

    void register(Course course) {
        registeredCourses.add(course);
    }

    void displayCourses() {
        System.out.println("Courses for " + name);
        for (Course course : registeredCourses) {
            System.out.println(course.code + " - " + course.title);
        }
    }
}

public class UniversityCourseRegistration {
    public static void main(String[] args) {
        // Registering a Student for Courses
        Course java = new Course("CS201", "Object-Oriented Programming");
        Course dbms = new Course("CS202", "Database Management Systems");

        Learner learner = new Learner("Riya");
        learner.register(java);
        learner.register(dbms);
        learner.displayCourses();
    }
}
