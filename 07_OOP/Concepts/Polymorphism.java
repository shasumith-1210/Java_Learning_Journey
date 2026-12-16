// Topic - 11 : Polymorphism

/*
 * POLYMORPHISM
 *
 * Runtime polymorphism allows a parent reference to refer to a child object.
 * The overridden method is selected according to the actual object.
 */

class Payment {
    void pay(double amount) {
        System.out.println("Processing payment of Rs. " + amount);
    }
}

class CardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using card");
    }
}

class UpiPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        // Parent References Holding Child Objects
        Payment payment;

        payment = new CardPayment();
        payment.pay(1200);

        payment = new UpiPayment();
        payment.pay(750);
    }
}
