package com.bridgelabz.addressbookapp.dto;

import jakarta.validation.constraints.NotBlank;

// DTO: the data the client sends in POST and PUT calls
public class AddressBookDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Address is required")
    private String address;

    // Needed to convert JSON into this object
    public AddressBookDTO() {
    }

    public AddressBookDTO(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
