package com.bridgelabz.addressbookapp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
Use Lombok Library to auto generate getters and setters for the DTO
- Add Lombok Dependency to POM File
*/
@Data                   // Lombok makes getters, setters, toString, equals and hashCode
@NoArgsConstructor      // needed to convert JSON into this object
@AllArgsConstructor
public class AddressBookDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Address is required")
    private String address;
}
