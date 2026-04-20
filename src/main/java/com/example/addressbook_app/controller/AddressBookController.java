package com.example.addressbook_app.controller;
/*
 * AddressBookController
 * Uses DTO and Model for structured data handling
 */


import com.example.addressbook.dto.AddressBookDTO;
import com.example.addressbook.model.AddressBook;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private Map<Integer, AddressBook> addressBookMap = new HashMap<>();

    // GET all
    @GetMapping
    public ResponseEntity<Collection<AddressBook>> getAll() {
        return ResponseEntity.ok(addressBookMap.values());
    }

    // GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<AddressBook> getById(@PathVariable int id) {
        return ResponseEntity.ok(addressBookMap.get(id));
    }

    // POST
    @PostMapping
    public ResponseEntity<String> create(@RequestBody AddressBookDTO dto) {
        AddressBook contact = new AddressBook();
        contact.setId(addressBookMap.size() + 1);
        contact.setName(dto.getName());
        contact.setCity(dto.getCity());

        addressBookMap.put(contact.getId(), contact);

        return ResponseEntity.ok("Contact created successfully");
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable int id, @RequestBody AddressBookDTO dto) {
        AddressBook contact = addressBookMap.get(id);

        if (contact != null) {
            contact.setName(dto.getName());
            contact.setCity(dto.getCity());
            return ResponseEntity.ok("Updated successfully");
        }
        return ResponseEntity.ok("Contact not found");
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        addressBookMap.remove(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}