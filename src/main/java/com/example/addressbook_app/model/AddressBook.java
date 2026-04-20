package com.example.addressbook_app.model;

/*
 * AddressBook Model
 * Represents actual data stored in system
 */



import lombok.Data;

@Data
public class AddressBook {
    private int id;
    private String name;
    private String city;
}