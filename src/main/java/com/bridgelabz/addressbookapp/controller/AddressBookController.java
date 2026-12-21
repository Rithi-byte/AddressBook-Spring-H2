package com.bridgelabz.addressbookapp.controller;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.dto.ResponseDTO;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
Introducing DTO and Model to AddressBook App
- Keep the DTO and Model simple with only few fields
- Use ResponseEntity to return JSON Response
*/
@RestController                  // return values are converted to JSON
@RequestMapping("/addressbook")        // common start of every URL here
@CrossOrigin                     // lets the Address Book UI call from another port
public class AddressBookController {

    @GetMapping({"", "/"})
    public ResponseEntity<ResponseDTO> getAll() {
        // The controller makes the Model itself for now
        return new ResponseEntity<>(new ResponseDTO("Get call success", List.of(new AddressBookData(1, new AddressBookDTO("Lisa", "Mumbai")))), HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable long id) {
        return new ResponseEntity<>(new ResponseDTO("Get call success for id: " + id, new AddressBookData(id, new AddressBookDTO("Lisa", "Mumbai"))), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> create(@Valid @RequestBody AddressBookDTO dto) {
        return new ResponseEntity<>(new ResponseDTO("Created data successfully", new AddressBookData(1, dto)), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable long id, @Valid @RequestBody AddressBookDTO dto) {
        return new ResponseEntity<>(new ResponseDTO("Updated data successfully for id: " + id, new AddressBookData(id, dto)), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable long id) {
        return new ResponseEntity<>(new ResponseDTO("Deleted data successfully for id: " + id, null), HttpStatus.OK);
    }
}
