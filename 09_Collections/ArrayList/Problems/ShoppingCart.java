// Topic - 1 : Shopping Cart

/*
 * SHOPPING CART
 *
 * Maintain a cart by adding products, changing quantities, removing products,
 * and calculating the total bill.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class ShoppingCart {
    static class Product {
        String name;
        double price;
        int quantity;

        Product(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        double getTotal() {
            return price * quantity;
        }

        public String toString() {
            return name + " | Price: " + price + " | Quantity: " + quantity;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();
        cart.add(new Product("Notebook", 60, 2));
        cart.add(new Product("Pen", 10, 5));

        double total = 0;
        for (Product product : cart) {
            System.out.println(product);
            total += product.getTotal();
        }

        System.out.printf("Total bill: Rs. %.2f%n", total);
        sc.close();
    }
}
