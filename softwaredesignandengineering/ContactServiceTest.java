package contacts;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import java.io.File;
import java.util.List;
import static org.junit.Assert.*;
public class ContactServiceTest {
    private ContactService service;
    private ContactDatabase database;
    private final String testDatabase = "test-contacts.db";
    @Before
    public void setUp() {
        new File(testDatabase).delete();
        database = new ContactDatabase("jdbc:sqlite:" + testDatabase);
        service = new ContactService(database);
    }
    @After
    public void tearDown() {
        new File(testDatabase).delete();
    }
    @Test
    public void testAddContact() {
        Contact c = new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        );
        service.addContact(c);
        assertEquals(c.getContactID(),
            service.getContact("1").getContactID());
    }
    @Test(expected = IllegalArgumentException.class)
    public void testDuplicateContact() {
        Contact c = new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        );
        service.addContact(c);
        service.addContact(c);
    }
    @Test
    public void testDeleteContact() {
        Contact c = new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        );
        service.addContact(c);
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }
    @Test
    public void testUpdateContact() {
        Contact c = new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        );
        service.addContact(c);
        service.updateContactFirstName("1", "Jane");
        assertEquals("Jane", service.getContact("1").getFirstName());
    }
    @Test
    public void testSearchContacts() {
        service.addContact(new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        ));
        List<Contact> results = service.searchContacts("john");
        assertEquals(1, results.size());
    }
    @Test
    public void testAlphabeticalSorting() {
        service.addContact(new Contact(
            "1", "John", "Smith", "1234567890", "123 Main Street"
        ));
        service.addContact(new Contact(
            "2", "Jane", "Adams", "1234567890", "456 Main Street"
        ));
        assertEquals("Adams",
            service.getContactsSortedByName().get(0).getLastName());
    }
    @Test
    public void testDatabasePersistence() {
        service.addContact(new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        ));
        ContactService reopenedService =
            new ContactService(database);
        assertNotNull(reopenedService.getContact("1"));
    }
}