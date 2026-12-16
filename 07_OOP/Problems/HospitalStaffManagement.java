// Topic - 7 : Hospital Staff Management

/*
 * HOSPITAL STAFF MANAGEMENT
 *
 * This program demonstrates inheritance and polymorphism
 * by representing different hospital staff roles.
 */

abstract class HospitalStaff {
    String name;

    HospitalStaff(String name) {
        this.name = name;
    }

    abstract void performDuty();
}

class Doctor extends HospitalStaff {
    Doctor(String name) {
        super(name);
    }

    @Override
    void performDuty() {
        System.out.println(name + " examines patients");
    }
}

class Nurse extends HospitalStaff {
    Nurse(String name) {
        super(name);
    }

    @Override
    void performDuty() {
        System.out.println(name + " monitors patient care");
    }
}

public class HospitalStaffManagement {
    public static void main(String[] args) {
        // Processing Staff through a Common Parent Type
        HospitalStaff[] staff = {new Doctor("Dr. Rao"), new Nurse("Anita")};
        for (HospitalStaff member : staff) {
            member.performDuty();
        }
    }
}
