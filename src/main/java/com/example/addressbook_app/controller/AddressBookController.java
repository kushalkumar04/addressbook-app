package com.example.addressbook_app.controller;

/*
 * AddressBookController
 * Handles basic REST API testing endpoints
 */



import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @GetMapping
    public String getMessage() {
        return "Address Book App is running!";
    }
}
    @PostMapping
    public ResponseEntity<String> create(@Valid @RequestBody AddressBookDTO dto) {
        return ResponseEntity.ok(service.createContact(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable int id, @Valid @RequestBody AddressBookDTO dto) {
        return ResponseEntity.ok(service.updateContact(id, dto));
    }