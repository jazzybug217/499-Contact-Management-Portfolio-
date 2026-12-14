package contacts;
public class Contact {
    private final String contactID;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;
    // Creates and validates a contact
    public Contact(String contactID, String firstName,
                   String lastName, String phone, String address) {
        if (contactID == null || contactID.isBlank()
                || contactID.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID");
        }
        this.contactID = contactID.trim();
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }
    // Gets contact ID
    public String getContactID() {
        return contactID;
    }
    // Gets first name
    public String getFirstName() {
        return firstName;
    }
    // Gets last name
    public String getLastName() {
        return lastName;
    }
    // Gets phone
    public String getPhone() {
        return phone;
    }
    // Gets address
    public String getAddress() {
        return address;
    }
    // Updates first name
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()
                || firstName.trim().length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }
        this.firstName = firstName.trim();
    }
    // Updates last name
    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()
                || lastName.trim().length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }
        this.lastName = lastName.trim();
    }
    // Validates phone number
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException(
                    "Phone must contain exactly 10 digits");
        }
        this.phone = phone;
    }
    // Updates address
    public void setAddress(String address) {
        if (address == null || address.isBlank()
                || address.trim().length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }
        this.address = address.trim();
    }
}