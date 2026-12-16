// Topic - 1 : Customer Support Ticket Formatter

/*
 * CUSTOMER SUPPORT TICKET FORMATTER
 *
 * This program cleans and formats customer details and complaint text
 * before displaying a support ticket.
 */

public class CustomerSupportTicketFormatter {
    public static void main(String[] args) {
        String customer = "  aarav shah ";
        String email = " AARAV@EXAMPLE.COM ";
        String complaint = "  my payment was deducted twice.  ";

        // Cleaning Customer Information
        customer = customer.strip().toLowerCase();
        email = email.strip().toLowerCase();
        complaint = complaint.strip();

        // Generating the Ticket Summary
        String ticket = String.format(
            "CUSTOMER SUPPORT TICKET%nCustomer: %s%nEmail: %s%nIssue: %s",
            customer, email, complaint
        );
        System.out.println(ticket);
    }
}
