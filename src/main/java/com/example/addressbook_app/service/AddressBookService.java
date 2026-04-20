package com.example.addressbook_app.service;

/*
 * AddressBookService
 * Handles business logic for AddressBook operations
 */

import com.example.addressbook.dto.AddressBookDTO;
import com.example.addressbook.model.AddressBook;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AddressBookService {

    private Map<Integer, AddressBook> addressBookMap = new HashMap<>();

    // Get all contacts
    public Collection<AddressBook> getAllContacts() {
        return addressBookMap.values();
    }

    // Get by ID
    public AddressBook getContactById(int id) {
        return addressBookMap.get(id);
    }

    // Create
    public String createContact(AddressBookDTO dto) {
        AddressBook contact = new AddressBook();
        contact.setId(addressBookMap.size() + 1);
        contact.setName(dto.getName());
        contact.setCity(dto.getCity());

        addressBookMap.put(contact.getId(), contact);

        return "Contact created successfully";
    }

    // Update
    public String updateContact(int id, AddressBookDTO dto) {
        AddressBook contact = addressBookMap.get(id);

        if (contact != null) {
            contact.setName(dto.getName());
            contact.setCity(dto.getCity());
            return "Updated successfully";
        }
        return "Contact not found";
    }

    // Delete
    public String deleteContact(int id) {
        addressBookMap.remove(id);
        return "Deleted successfully";
    }
}