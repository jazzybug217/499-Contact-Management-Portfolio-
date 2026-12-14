
package contacts;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactDatabase {

    // SQLite database location
    private final String databaseUrl;

    // Default database
    public ContactDatabase() {
        this("jdbc:sqlite:contacts.db");
    }

    // Allows a separate database for testing
    public ContactDatabase(String databaseUrl) {
        this.databaseUrl = databaseUrl;
        initializeDatabase();
    }

    // Creates the contacts table
    private void initializeDatabase() {
        String sql = """
            CREATE TABLE IF NOT EXISTS contacts (
                contact_id TEXT PRIMARY KEY,
                first_name TEXT NOT NULL,
                last_name TEXT NOT NULL,
                phone TEXT NOT NULL,
                address TEXT NOT NULL
            )
            """;

        try (Connection connection =
                     DriverManager.getConnection(databaseUrl);
             Statement statement = connection.createStatement()) {

            statement.execute(sql);

        } catch (SQLException e) {
            throw new RuntimeException("Database creation failed", e);
        }
    }

    // Adds a contact
    public void insertContact(Contact contact) {
        String sql = """
            INSERT INTO contacts
            (contact_id, first_name, last_name, phone, address)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection connection =
                     DriverManager.getConnection(databaseUrl);
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, contact.getContactID());
            statement.setString(2, contact.getFirstName());
            statement.setString(3, contact.getLastName());
            statement.setString(4, contact.getPhone());
            statement.setString(5, contact.getAddress());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Contact could not be added", e);
        }
    }

    // Finds a contact by ID
    public Contact findContactById(String contactID) {
        String sql = "SELECT * FROM contacts WHERE contact_id = ?";

        try (Connection connection =
                     DriverManager.getConnection(databaseUrl);
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, contactID);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return createContact(result);
                }
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Contact could not be found", e);
        }
    }

    // Gets all contacts
    public List<Contact> findAllContacts() {
        List<Contact> contacts = new ArrayList<>();

        String sql = "SELECT * FROM contacts ORDER BY contact_id";

        try (Connection connection =
                     DriverManager.getConnection(databaseUrl);
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                contacts.add(createContact(result));
            }

            return contacts;

        } catch (SQLException e) {
            throw new RuntimeException("Contacts could not be loaded", e);
        }
    }

    // Updates a contact
    public void updateContact(Contact contact) {
        String sql = """
            UPDATE contacts
            SET first_name = ?, last_name = ?, phone = ?, address = ?
            WHERE contact_id = ?
            """;

        try (Connection connection =
                     DriverManager.getConnection(databaseUrl);
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, contact.getFirstName());
            statement.setString(2, contact.getLastName());
            statement.setString(3, contact.getPhone());
            statement.setString(4, contact.getAddress());
            statement.setString(5, contact.getContactID());

            int updated = statement.executeUpdate();

            if (updated == 0) {
                throw new IllegalArgumentException("Contact not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Contact could not be updated", e);
        }
    }

    // Deletes a contact
    public void deleteContact(String contactID) {
        String sql = "DELETE FROM contacts WHERE contact_id = ?";

        try (Connection connection =
                     DriverManager.getConnection(databaseUrl);
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, contactID);

            int deleted = statement.executeUpdate();

            if (deleted == 0) {
                throw new IllegalArgumentException("Contact not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Contact could not be deleted", e);
        }
    }

    // Converts database information into a Contact object
    private Contact createContact(ResultSet result)
            throws SQLException {

        return new Contact(
            result.getString("contact_id"),
            result.getString("first_name"),
            result.getString("last_name"),
            result.getString("phone"),
            result.getString("address")
        );
    }
}
