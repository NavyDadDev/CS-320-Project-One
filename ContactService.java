package contactservice;

import java.util.HashMap;

public class ContactService {

    private HashMap<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {

        if (contact == null) {
            throw new IllegalArgumentException(
                    "Contact cannot be null");
        }

        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException(
                    "Duplicate contact ID");
        }

        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {

        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException(
                    "Contact ID not found");
        }

        contacts.remove(contactId);
    }

    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    public void updateFirstName(String contactId, String firstName) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException(
                    "Contact ID not found");
        }

        contact.setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException(
                    "Contact ID not found");
        }

        contact.setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException(
                    "Contact ID not found");
        }

        contact.setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException(
                    "Contact ID not found");
        }

        contact.setAddress(address);
    }
}
