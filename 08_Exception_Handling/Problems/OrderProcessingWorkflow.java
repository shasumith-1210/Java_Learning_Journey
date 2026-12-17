// Topic - 7 : Order Processing Workflow
/*
 * ORDER PROCESSING WORKFLOW
 * Pass a payment failure through multiple methods using a checked exception.
 */
class PaymentFailedException extends Exception {
    PaymentFailedException(String message) { super(message); }
}
public class OrderProcessingWorkflow {
    static void processPayment() throws PaymentFailedException {
        throw new PaymentFailedException("Payment gateway declined the payment.");
    }

    static void placeOrder() throws PaymentFailedException {
        processPayment();
    }

    public static void main(String[] args) {
        try {
            placeOrder();
        } catch (PaymentFailedException e) {
            System.out.println("Order not placed: " + e.getMessage());
        }
    }
}
