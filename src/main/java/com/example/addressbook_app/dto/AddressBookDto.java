package com.example.addressbook_app.dto;

/*
 * AddressBookDTO
 * Used to receive data from client (request body)
 */



import lombok.Data;

@Data
public class AddressBookDto {
    private String name;
    private String city;
}