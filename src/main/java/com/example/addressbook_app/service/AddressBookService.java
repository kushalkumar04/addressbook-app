package com.example.addressbook_app.service;

/*
 * AddressBookService
 * Stores data in memory using List
 * Simulates database behavior
 */



import com.example.addressbook.dto.AddressBookDTO;
import com.example.addressbook.model.AddressBook;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AddressBookService {

    private List<AddressBook> addressBookList = new ArrayList<>();
    private int idCounter = 1;

    // Get all
    public List<AddressBook> getAllContacts() {
        return addressBookList;
    }

    // Get by ID
    public AddressBook getContactById(int id) {
        return addressBookList.stream()
                .filter(contact -> contact.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Create
    public String createContact(AddressBookDTO dto) {
        AddressBook contact = new AddressBook();
        contact.setId(idCounter++);
        contact.setName(dto.getName());
        contact.setCity(dto.getCity());

        addressBookList.add(contact);

        return "Contact created successfully";
    }

    // Update
    public String updateContact(int id, AddressBookDTO dto) {
        AddressBook contact = getContactById(id);

        if (contact != null) {
            contact.setName(dto.getName());
            contact.setCity(dto.getCity());
            return "Updated successfully";
        }
        return "Contact not found";
    }

    // Delete
    public String deleteContact(int id) {
        AddressBook contact = getContactById(id);

        if (contact != null) {
            addressBookList.remove(contact);
            return "Deleted successfully";
        }
        return "Contact not found";
    }
}