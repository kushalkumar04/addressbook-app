package com.example.addressbook_app.exception;
/*
 * Custom exception for AddressBook errors
 */



public class AddressBookException extends RuntimeException {

    public AddressBookException(String message) {
        super(message);
    }
}