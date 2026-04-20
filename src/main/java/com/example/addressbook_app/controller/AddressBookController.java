package com.example.addressbook_app.controller;
/*
 * AddressBookController
 * Handles CRUD operations using REST APIs
 * Demonstrates HTTP methods with ResponseEntity
 */



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    // Temporary in-memory storage (UC2 level)
    private Map<Integer, String> addressBook = new HashMap<>();

    // GET all
    @GetMapping
    public ResponseEntity<Map<Integer, String>> getAllContacts() {
        return ResponseEntity.ok(addressBook);
    }

    // GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<String> getContactById(@PathVariable int id) {
        return ResponseEntity.ok(addressBook.getOrDefault(id, "Contact not found"));
    }

    // POST
    @PostMapping
    public ResponseEntity<String> createContact(@RequestParam int id, @RequestParam String name) {
        addressBook.put(id, name);
        return ResponseEntity.ok("Contact added successfully");
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<String> updateContact(@PathVariable int id, @RequestParam String name) {
        if (addressBook.containsKey(id)) {
            addressBook.put(id, name);
            return ResponseEntity.ok("Contact updated successfully");
        }
        return ResponseEntity.ok("Contact not found");
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable int id) {
        addressBook.remove(id);
        return ResponseEntity.ok("Contact deleted successfully");
    }
}