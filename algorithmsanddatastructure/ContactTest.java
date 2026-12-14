package contacts;
import org.junit.Test;
import static org.junit.Assert.*;
public class ContactTest {
    @Test
    public void testValidContact() {
        Contact c = new Contact(
            "1", "John", "Doe", "1234567890", "123 Main Street"
        );
        assertEquals("John", c.getFirstName());
        assertEquals("Doe", c.getLastName());
    }
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidID() {
        new Contact(null, "John", "Doe", "1234567890", "123 Main");
    }
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidPhone() {
        new Contact("1", "John", "Doe", "12345", "123 Main");
    }
    @Test(expected = IllegalArgumentException.class)
    public void testBlankName() {
        new Contact("1", "", "Doe", "1234567890", "123 Main");
    }
    @Test(expected = IllegalArgumentException.class)
    public void testBlankAddress() {
        new Contact("1", "John", "Doe", "1234567890", "");
    }
}