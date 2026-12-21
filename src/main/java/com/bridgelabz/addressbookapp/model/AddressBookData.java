package com.bridgelabz.addressbookapp.model;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;

// Model: the data the app keeps, with an id
public class AddressBookData {
    private long id;
    private String name;
    private String address;

    public AddressBookData(long id, AddressBookDTO dto) {
        this.id = id;
        updateData(dto);
    }

    // Copies the new values from the DTO
    public void updateData(AddressBookDTO dto) {
        this.name = dto.getName();
        this.address = dto.getAddress();
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }
}
