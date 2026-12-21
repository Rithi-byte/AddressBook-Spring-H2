package com.bridgelabz.addressbookapp.model;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import lombok.Getter;
import lombok.ToString;

// Model: the data the app keeps, with an id
@Getter       // Lombok makes the getters
@ToString     // Lombok makes toString, used in the logs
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
}
