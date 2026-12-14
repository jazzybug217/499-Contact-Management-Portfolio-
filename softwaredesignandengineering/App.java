package edu.snhu;
import contacts.Contact;
import contacts.ContactService;
public class App {
    public static void main(String[] args) {
        // Connect to the contact service and SQLite
        ContactService service = new ContactService();
        // Display saved contacts
        System.out.println("Contact Management Application");
        System.out.println("--------------------------------");
        for (Contact contact : service.getContactsSortedByName()) {
            System.out.println(
                contact.getFirstName() + " "
                + contact.getLastName()
                + " | " + contact.getPhone()
            );
        }
        System.out.println("--------------------------------");
        System.out.println("Total contacts: " + service.getContactCount());
    }
}