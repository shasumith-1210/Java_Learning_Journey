// Topic - 3 : Constructors

/*
 * CONSTRUCTORS
 *
 * A constructor initializes a newly created object.
 * It has the same name as its class and has no return type.
 */

class Product {
    String name;
    double price;

    Product() {
        name = "Unknown Product";
        price = 0;
    }

    void display() {
        System.out.println(name + " : Rs. " + price);
    }
}

public class Constructors {
    public static void main(String[] args) {
        // Creating an Object with the Default Constructor
        Product product = new Product();
        product.display();
    }
}
