package contacts;

import org.junit.Test;
import static org.junit.Assert.*;

public class ContactServiceTest {

    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact c = new Contact("1", "John", "Doe", "1234567890", "123 Street");
        service.addContact(c);
        assertEquals(c, service.getContact("1"));
    }

    @Test
    public void testAddDuplicateContact() {
        ContactService service = new ContactService();
        Contact c1 = new Contact("1", "John", "Doe", "1234567890", "123 Street");
        service.addContact(c1);
        try {
            service.addContact(c1);
            fail("Expected exception for duplicate ID");
        } catch (IllegalArgumentException e) {}
    }

    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();
        Contact c = new Contact("1", "John", "Doe", "1234567890", "123 Street");
        service.addContact(c);
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }

    @Test
    public void testUpdateContact() {
        ContactService service = new ContactService();
        Contact c = new Contact("1", "John", "Doe", "1234567890", "123 Street");
        service.addContact(c);

        service.updateContactFirstName("1", "Jane");
        service.updateContactLastName("1", "Smith");
        service.updateContactPhone("1", "0987654321");
        service.updateContactAddress("1", "456 Avenue");

        Contact updated = service.getContact("1");
        assertEquals("Jane", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Avenue", updated.getAddress());
    }
}