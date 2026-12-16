// Topic - 5 : this Keyword

/*
 * THIS KEYWORD
 *
 * The this keyword refers to the current object.
 * It helps distinguish instance fields from parameters and can call constructors.
 */

class Mobile {
    String brand;
    String model;

    Mobile(String brand, String model) {
        // Referring to Current Object Fields
        this.brand = brand;
        this.model = model;
    }

    void display() {
        System.out.println(this.brand + " " + this.model);
    }
}

public class ThisKeyword {
    public static void main(String[] args) {
        // Creating an Object
        Mobile phone = new Mobile("Samsung", "Galaxy");
        phone.display();
    }
}
