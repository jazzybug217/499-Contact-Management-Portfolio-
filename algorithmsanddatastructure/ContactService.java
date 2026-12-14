package contacts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
public class ContactService {
    // Stores contacts by ID
    private final Map<String, Contact> contacts = new HashMap<>();
    // Organizes contacts alphabetically
    private final TreeMap<String, Contact> nameIndex = new TreeMap<>();
    // Connects to SQLite
    private final ContactDatabase database;
    // Default constructor
    public ContactService() {
        this(new ContactDatabase());
    }
    // Constructor that accepts a database
    public ContactService(ContactDatabase database) {
        if (database == null) {
            throw new IllegalArgumentException("Database cannot be null");
        }
        this.database = database;
        // Loads saved contacts
        for (Contact contact : database.findAllContacts()) {
            addToMemory(contact);
        }
    }
    // Adds a contact
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactID())) {
            throw new IllegalArgumentException("Duplicate contact ID");
        }
        database.insertContact(contact);
        addToMemory(contact);
    }
    // Stores contact in memory
    private void addToMemory(Contact contact) {
        contacts.put(contact.getContactID(), contact);
        nameIndex.put(createNameKey(contact), contact);
    }
    // Deletes a contact
    public void deleteContact(String id) {
        Contact contact = getRequiredContact(id);
        database.deleteContact(id);
        contacts.remove(id);
        nameIndex.remove(createNameKey(contact));
    }
    // Gets a contact by ID
    public Contact getContact(String id) {
        return contacts.get(id);
    }
    // Updates first name
    public void updateContactFirstName(String id, String name) {
        Contact old = getRequiredContact(id);
        Contact updated = new Contact(
            id, name, old.getLastName(),
            old.getPhone(), old.getAddress()
        );
        updateStoredContact(old, updated);
    }
    // Updates last name
    public void updateContactLastName(String id, String name) {
        Contact old = getRequiredContact(id);
        Contact updated = new Contact(
            id, old.getFirstName(), name,
            old.getPhone(), old.getAddress()
        );
        updateStoredContact(old, updated);
    }
    // Updates phone
    public void updateContactPhone(String id, String phone) {
        Contact old = getRequiredContact(id);
        Contact updated = new Contact(
            id, old.getFirstName(), old.getLastName(),
            phone, old.getAddress()
        );
        updateStoredContact(old, updated);
    }
    // Updates address
    public void updateContactAddress(String id, String address) {
        Contact old = getRequiredContact(id);
        Contact updated = new Contact(
            id, old.getFirstName(), old.getLastName(),
            old.getPhone(), address
        );
        updateStoredContact(old, updated);
    }
    // Saves changes to SQLite and memory
    private void updateStoredContact(Contact old, Contact updated) {
        database.updateContact(updated);
        nameIndex.remove(createNameKey(old));
        contacts.put(updated.getContactID(), updated);
        nameIndex.put(createNameKey(updated), updated);
    }
    // Finds contact or reports an error
    private Contact getRequiredContact(String id) {
        Contact contact = contacts.get(id);
        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }
        return contact;
    }
    // Creates alphabetical sorting key
    private String createNameKey(Contact contact) {
        return contact.getLastName().toLowerCase(Locale.ROOT)
            + "|" + contact.getFirstName().toLowerCase(Locale.ROOT)
            + "|" + contact.getContactID();
    }
    // Searches first and last names
    public List<Contact> searchContacts(String term) {
        if (term == null || term.isBlank()) {
            throw new IllegalArgumentException("Search cannot be blank");
        }
        String search = term.toLowerCase(Locale.ROOT).trim();
        List<Contact> results = new ArrayList<>();
        for (Contact contact : nameIndex.values()) {
            if (contact.getFirstName().toLowerCase(Locale.ROOT).contains(search)
                || contact.getLastName().toLowerCase(Locale.ROOT).contains(search)) {
                results.add(contact);
            }
        }
        return results;
    }
    // Returns alphabetically sorted contacts
    public List<Contact> getContactsSortedByName() {
        return new ArrayList<>(nameIndex.values());
    }
    // Returns contact count
    public int getContactCount() {
        return contacts.size();
    }
}