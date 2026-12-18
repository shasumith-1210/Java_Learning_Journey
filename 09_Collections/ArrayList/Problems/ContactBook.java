// Topic - 3 : Contact Book

/*
 * CONTACT BOOK
 *
 * Store contact names and phone numbers, then search for a contact by name.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class ContactBook {
    static class Contact {
        String name;
        String phone;

        Contact(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }

        public String toString() {
            return name + " - " + phone;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Contact> contacts = new ArrayList<>();
        contacts.add(new Contact("Aarav", "9876543210"));
        contacts.add(new Contact("Diya", "9876501234"));

        System.out.print("Search contact name: ");
        String search = sc.nextLine();
        boolean found = false;

        for (Contact contact : contacts) {
            if (contact.name.equalsIgnoreCase(search)) {
                System.out.println("Found: " + contact);
                found = true;
                break;
            }
        }

        if (!found) System.out.println("Contact not found.");
        sc.close();
    }
}
