// Topic - 5 : Shopping Cart

/*
 * SHOPPING CART
 *
 * This program models products and a shopping cart using composition
 * and methods that calculate the cart total.
 */

import java.util.ArrayList;
import java.util.List;

class CartProduct {
    String name;
    double price;

    CartProduct(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Cart {
    private List<CartProduct> products = new ArrayList<>();

    void addProduct(CartProduct product) {
        products.add(product);
    }

    double calculateTotal() {
        double total = 0;
        for (CartProduct product : products) {
            total += product.price;
        }
        return total;
    }

    void displayItems() {
        for (CartProduct product : products) {
            System.out.println(product.name + " : Rs. " + product.price);
        }
    }
}

public class ShoppingCart {
    public static void main(String[] args) {
        // Adding Products to the Cart
        Cart cart = new Cart();
        cart.addProduct(new CartProduct("Keyboard", 1200));
        cart.addProduct(new CartProduct("Mouse", 650));
        cart.addProduct(new CartProduct("USB Hub", 900));

        // Displaying Cart Summary
        cart.displayItems();
        System.out.println("Total : Rs. " + cart.calculateTotal());
    }
}
