//============================================================================
// Name        : ContactService.java
// Author      : Kenneth Greer Jr
//============================================================================

import java.util.HashMap;
import java.util.Map;

// the ContactService class manages adding, deleting, and updating contacts
public class ContactService {

    // HashMap stores contacts in memory using contact ID as the key
    private final Map<String, Contact> contacts = new HashMap<>();

    // adds a new contact to the collection
    public void addContact(Contact contact) {

        // make sure the contact object itself is not null
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        // ensure the contact ID is unique before adding
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID must be unique");
        }

        // store the contact using its ID as the key
        contacts.put(contact.getContactId(), contact);
    }

    // deletes a contact using its ID
    public void deleteContact(String contactId) {

        // Check that the ID exists before trying to remove it.
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found");
        }

        // remove the contact from the map
        contacts.remove(contactId);
    }



    // updates the fields
    public void updateFirstName(String contactId, String firstName) {
        Contact contact = findContact(contactId);
        contact.setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        Contact contact = findContact(contactId);
        contact.setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        Contact contact = findContact(contactId);
        contact.setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        Contact contact = findContact(contactId);
        contact.setAddress(address);
    }



    // returns the contact object associated with the given ID
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // helper method to locate a contact by ID
    private Contact findContact(String contactId) {

        // throw an exception if the ID is null or does not exist
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found");
        }

        // return the matching contact
        return contacts.get(contactId);
    }
}