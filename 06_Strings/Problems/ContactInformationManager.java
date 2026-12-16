// Topic - 2 : Contact Information Manager

/*
 * CONTACT INFORMATION MANAGER
 *
 * This program validates and formats basic contact information.
 * The checks are educational and are not complete production validation.
 */

public class ContactInformationManager {
    public static void main(String[] args) {
        String name = "  Meera Patel ";
        String email = "meera.patel@example.com";
        String phone = "+91-98765-43210";

        // Normalizing Contact Details
        name = name.strip();
        email = email.strip().toLowerCase();
        phone = phone.replace("-", "").replace(" ", "");

        // Basic Validation
        boolean validEmail = email.contains("@") && email.indexOf('@') < email.lastIndexOf('.');
        boolean validPhone = phone.matches("\\+?\\d{10,13}");

        // Displaying Contact Information
        System.out.println("Name : " + name);
        System.out.println("Email : " + email);
        System.out.println("Email Format Looks Valid : " + validEmail);
        System.out.println("Phone : " + phone);
        System.out.println("Phone Format Looks Valid : " + validPhone);
    }
}
