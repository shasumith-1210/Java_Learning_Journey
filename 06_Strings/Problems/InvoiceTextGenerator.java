// Topic - 8 : Invoice Text Generator

/*
 * INVOICE TEXT GENERATOR
 *
 * This program generates a simple text invoice using String formatting.
 */

public class InvoiceTextGenerator {
    public static void main(String[] args) {
        String customer = "Meera Patel";
        String item = "Wireless Keyboard";
        int quantity = 2;
        double unitPrice = 1299.50;

        // Calculating Invoice Amounts
        double subtotal = quantity * unitPrice;
        double tax = subtotal * 0.18;
        double total = subtotal + tax;

        // Generating the Invoice
        String invoice = String.format(
            "INVOICE%nCustomer: %s%nItem: %s%nQuantity: %d%nUnit Price: Rs. %.2f%nSubtotal: Rs. %.2f%nTax: Rs. %.2f%nTotal: Rs. %.2f",
            customer, item, quantity, unitPrice, subtotal, tax, total
        );
        System.out.println(invoice);
    }
}
