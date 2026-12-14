package contacts;

import org.junit.Test;
import static org.junit.Assert.*;

public class ContactTest {

    @Test
    public void testValidContactCreation() {
        Contact c = new Contact("123", "John", "Doe", "1234567890", "123 Main St");
        assertEquals("123", c.getContactID());
        assertEquals("John", c.getFirstName());
        assertEquals("Doe", c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("123 Main St", c.getAddress());
    }

    @Test
    public void testInvalidContactID() {
        try {
            new Contact(null, "John", "Doe", "1234567890", "123 Main St");
            fail("Expected exception for null ID");
        } catch (IllegalArgumentException e) {}

        try {
            new Contact("12345678901", "John", "Doe", "1234567890", "123 Main St");
            fail("Expected exception for too long ID");
        } catch (IllegalArgumentException e) {}
    }

    @Test
    public void testInvalidPhone() {
        try {
            new Contact("1", "John", "Doe", "12345", "123 Main St");
            fail("Expected exception for invalid phone");
        } catch (IllegalArgumentException e) {}

        try {
            new Contact("1", "John", "Doe", null, "123 Main St");
            fail("Expected exception for null phone");
        } catch (IllegalArgumentException e) {}
    }
}
