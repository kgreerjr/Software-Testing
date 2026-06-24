//============================================================================
// Name        : Contact.java
// Author      : Kenneth Greer Jr
//============================================================================

// the Contact class stores all information for a single contact
public class Contact {
    // contactId is final because it cannot be changed after creation
    private final String contactId;

    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    // constructor used to create a new Contact object
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {

        // validate contact ID, must not be null and must be 10 characters or fewer
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID");
        }

        // validate first name, must not be null and must be 10 characters or fewer
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }

        // validate last name, must not be null and must be 10 characters or fewer
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }

        // validate phone number, must not be null and must be exactly 10 digits
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        // validate address, must not be null and must be 30 characters or fewer
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }

        // assign validated values to fields
        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }


    // getters for fields
    public String getContactId() {
        return contactId;
    }
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    // setters for fields
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }
        this.address = address;
    }
}