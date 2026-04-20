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