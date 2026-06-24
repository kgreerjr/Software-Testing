//============================================================================
// Name        : ContactTest.java
// Author      : Kenneth Greer Jr
//============================================================================

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// unit tests for the Contact class
public class ContactTest {

    // test that a valid contact can be created successfully
    @Test
    public void testValidContactCreation() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");

        assertEquals("123", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    // test that contact ID cannot be null
    @Test
    public void testContactIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Doe", "1234567890", "123 Main Street");
        });
    }

    // test that contact ID cannot be longer than 10 characters
    @Test
    public void testContactIdCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Doe", "1234567890", "123 Main Street");
        });
    }

    // test that contact ID is not updatable — the value remains unchanged after other fields are updated
    @Test
    public void testContactIdIsNotUpdatable() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        contact.setFirstName("Jane");
        contact.setLastName("Smith");
        contact.setPhone("0987654321");
        contact.setAddress("456 Oak Avenue");
        assertEquals("123", contact.getContactId());
    }

    // test that first name cannot be null
    @Test
    public void testFirstNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", null, "Doe", "1234567890", "123 Main Street");
        });
    }

    // test that first name cannot be longer than 10 characters
    @Test
    public void testFirstNameCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "Christopher", "Doe", "1234567890", "123 Main Street");
        });
    }

    // test that last name cannot be null
    @Test
    public void testLastNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", null, "1234567890", "123 Main Street");
        });
    }

    // test that last name cannot be longer than 10 characters
    @Test
    public void testLastNameCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Christopher", "1234567890", "123 Main Street");
        });
    }

    // test that phone number cannot be null
    @Test
    public void testPhoneCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Doe", null, "123 Main Street");
        });
    }

    // test that phone number must contain exactly 10 digits
    @Test
    public void testPhoneMustBeExactly10Digits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Doe", "12345", "123 Main Street");
        });
    }

    // test that address cannot be null
    @Test
    public void testAddressCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Doe", "1234567890", null);
        });
    }

    // test that address cannot be longer than 30 characters
    @Test
    public void testAddressCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Doe", "1234567890", "1234567890123456789012345678901");
        });
    }

    // test updating the first name
    @Test
    public void testUpdateFirstName() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        contact.setFirstName("Jane");
        assertEquals("Jane", contact.getFirstName());
    }

    // test that setting first name to null throws an exception
    @Test
    public void testSetFirstNameNullThrows() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName(null);
        });
    }

    // test that setting first name too long throws an exception
    @Test
    public void testSetFirstNameTooLongThrows() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName("Christopher");
        });
    }

    // test updating the last name
    @Test
    public void testUpdateLastName() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        contact.setLastName("Smith");
        assertEquals("Smith", contact.getLastName());
    }

    // test that setting last name to null throws an exception
    @Test
    public void testSetLastNameNullThrows() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName(null);
        });
    }

    // test that setting last name too long throws an exception
    @Test
    public void testSetLastNameTooLongThrows() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("Christopher");
        });
    }

    // test updating the phone number
    @Test
    public void testUpdatePhone() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());
    }

    // test that setting phone to null throws an exception
    @Test
    public void testSetPhoneNullThrows() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone(null);
        });
    }

    // test that setting phone to an invalid format throws an exception
    @Test
    public void testSetPhoneInvalidThrows() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("12345");
        });
    }

    // test updating the address
    @Test
    public void testUpdateAddress() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        contact.setAddress("456 Oak Avenue");
        assertEquals("456 Oak Avenue", contact.getAddress());
    }

    // test that setting address to null throws an exception
    @Test
    public void testSetAddressNullThrows() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress(null);
        });
    }

    // test that setting address too long throws an exception
    @Test
    public void testSetAddressTooLongThrows() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main Street");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("1234567890123456789012345678901");
        });
    }
}