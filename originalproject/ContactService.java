package contacts;

import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        if(contacts.containsKey(contact.getContactID()))
            throw new IllegalArgumentException("Duplicate ID");
        contacts.put(contact.getContactID(), contact);
    }

    public void deleteContact(String contactID) {
        contacts.remove(contactID);
    }

    public Contact getContact(String contactID) {
        return contacts.get(contactID);
    }

    public void updateContactFirstName(String contactID, String firstName) {
        Contact c = contacts.get(contactID);
        if(c != null) c.setFirstName(firstName);
    }
    public void updateContactLastName(String contactID, String lastName) {
        Contact c = contacts.get(contactID);
        if(c != null) c.setLastName(lastName);
    }
    public void updateContactPhone(String contactID, String phone) {
        Contact c = contacts.get(contactID);
        if(c != null) c.setPhone(phone);
    }
    public void updateContactAddress(String contactID, String address) {
        Contact c = contacts.get(contactID);
        if(c != null) c.setAddress(address);
    }
}