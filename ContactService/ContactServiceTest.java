//============================================================================
// Name        : ContactServiceTest.java
// Author      : Kenneth Greer Jr
//============================================================================

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// unit tests for the ContactService class
public class ContactServiceTest {

    // test that a contact can be added successfully
    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Main Street");

        service.addContact(contact);

        assertEquals(contact, service.getContact("001"));
    }

    // test that duplicate contact IDs are not allowed
    @Test
    public void testAddDuplicateContactId() {
        ContactService service = new ContactService();
        Contact contact1 = new Contact("001", "John", "Doe", "1234567890", "123 Main Street");
        Contact contact2 = new Contact("001", "Jane", "Smith", "0987654321", "456 Oak Avenue");

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }

    // test that a contact can be deleted successfully
    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.deleteContact("001");

        assertNull(service.getContact("001"));
    }

    // test deleting a contact that does not exist
    @Test
    public void testDeleteNonexistentContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("999");
        });
    }

    // test updating a contact's first name
    @Test
    public void testUpdateFirstName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateFirstName("001", "Jane");

        assertEquals("Jane", service.getContact("001").getFirstName());
    }

    // test that updating first name with null throws an exception
    @Test
    public void testUpdateFirstNameNullThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("001", null);
        });
    }

    // test that updating first name with a value that is too long throws an exception
    @Test
    public void testUpdateFirstNameTooLongThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("001", "Christopher");
        });
    }

    // test that updating first name for a nonexistent contact throws an exception
    @Test
    public void testUpdateFirstNameNonexistentContactThrows() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("999", "Jane");
        });
    }

    // test updating a contact's last name
    @Test
    public void testUpdateLastName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateLastName("001", "Smith");

        assertEquals("Smith", service.getContact("001").getLastName());
    }

    // test that updating last name with null throws an exception
    @Test
    public void testUpdateLastNameNullThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("001", null);
        });
    }

    // test that updating last name with a value that is too long throws an exception
    @Test
    public void testUpdateLastNameTooLongThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("001", "Christopher");
        });
    }

    // test that updating last name for a nonexistent contact throws an exception
    @Test
    public void testUpdateLastNameNonexistentContactThrows() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("999", "Smith");
        });
    }

    // test updating a contact's phone number
    @Test
    public void testUpdatePhone() {
        ContactService service = new ContactService();
        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updatePhone("001", "0987654321");

        assertEquals("0987654321", service.getContact("001").getPhone());
    }

    // test that updating phone with null throws an exception
    @Test
    public void testUpdatePhoneNullThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhone("001", null);
        });
    }

    // test that updating phone with an invalid format throws an exception
    @Test
    public void testUpdatePhoneInvalidThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhone("001", "12345");
        });
    }

    // test that updating phone for a nonexistent contact throws an exception
    @Test
    public void testUpdatePhoneNonexistentContactThrows() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhone("999", "0987654321");
        });
    }

    // test updating a contact's address
    @Test
    public void testUpdateAddress() {
        ContactService service = new ContactService();
        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateAddress("001", "456 Oak Avenue");

        assertEquals("456 Oak Avenue", service.getContact("001").getAddress());
    }

    // test that updating address with null throws an exception
    @Test
    public void testUpdateAddressNullThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateAddress("001", null);
        });
    }

    // test that updating address with a value that is too long throws an exception
    @Test
    public void testUpdateAddressTooLongThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("001", "John", "Doe", "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateAddress("001", "1234567890123456789012345678901");
        });
    }

    // test that updating address for a nonexistent contact throws an exception
    @Test
    public void testUpdateAddressNonexistentContactThrows() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateAddress("999", "456 Oak Avenue");
        });
    }
}