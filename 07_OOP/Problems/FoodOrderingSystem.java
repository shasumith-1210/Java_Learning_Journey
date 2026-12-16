// Topic - 8 : Food Ordering System

/*
 * FOOD ORDERING SYSTEM
 *
 * This program uses interfaces to define payment behaviour
 * and allows multiple payment implementations.
 */

interface PaymentMode {
    void pay(double amount);
}

class CardMode implements PaymentMode {
    public void pay(double amount) {
        System.out.println("Card payment completed: Rs. " + amount);
    }
}

class UpiMode implements PaymentMode {
    public void pay(double amount) {
        System.out.println("UPI payment completed: Rs. " + amount);
    }
}

public class FoodOrderingSystem {
    public static void main(String[] args) {
        // Selecting a Payment Implementation
        PaymentMode payment = new UpiMode();
        payment.pay(485);

        payment = new CardMode();
        payment.pay(720);
    }
}
