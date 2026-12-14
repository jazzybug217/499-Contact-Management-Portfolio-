
package contacts;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;

import static org.junit.Assert.*;

public class ContactDatabaseTest {

    private ContactDatabase database;
    private final String testDatabase = "database-test.db";

    @Before
    public void setUp() {
        new File(testDatabase).delete();
        database = new ContactDatabase("jdbc:sqlite:" + testDatabase);
    }

    @After
    public void tearDown() {
        new File(testDatabase).delete();
    }

    @Test
    public void testInsertAndRetrieveContact() {
        Contact contact = new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        );

        database.insertContact(contact);

        Contact result = database.findContactById("1");

        assertNotNull(result);
        assertEquals("John", result.getFirstName());
        assertEquals("Doe", result.getLastName());
    }

    @Test
    public void testUpdateContact() {
        Contact contact = new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        );

        database.insertContact(contact);

        Contact updated = new Contact(
            "1", "Jane", "Doe", "1234567890", "123 Main Street"
        );

        database.updateContact(updated);

        assertEquals(
            "Jane",
            database.findContactById("1").getFirstName()
        );
    }

    @Test
    public void testDeleteContact() {
        Contact contact = new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        );

        database.insertContact(contact);
        database.deleteContact("1");

        assertNull(database.findContactById("1"));
    }

    @Test
    public void testFindAllContacts() {
        database.insertContact(new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        ));

        database.insertContact(new Contact(
            "2", "Jane", "Smith", "9876543210", "456 Main Street"
        ));

        assertEquals(2, database.findAllContacts().size());
    }
}
