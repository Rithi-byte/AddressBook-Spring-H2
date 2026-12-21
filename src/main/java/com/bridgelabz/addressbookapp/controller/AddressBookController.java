package com.bridgelabz.addressbookapp.controller;

import com.bridgelabz.addressbookapp.dto.ResponseDTO;
import java.util.Map;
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
Create a Rest Controller to demonstrate the various HTTP Methods
- Use ResponseEntity to return JSON Response
- Test GET, GET by ID, POST, PUT to Update by ID, and DELETE using CURL
*/
@RestController                  // return values are converted to JSON
@RequestMapping("/addressbook")        // common start of every URL here
@CrossOrigin                     // lets the Address Book UI call from another port
public class AddressBookController {

    @GetMapping({"", "/"})
    public ResponseEntity<ResponseDTO> getAll() {
        return new ResponseEntity<>(new ResponseDTO("Get call success", null), HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable long id) {
        return new ResponseEntity<>(new ResponseDTO("Get call success for id: " + id, null), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> create(@RequestBody Map<String, Object> body) {
        return new ResponseEntity<>(new ResponseDTO("Created data successfully", body), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable long id, @RequestBody Map<String, Object> body) {
        return new ResponseEntity<>(new ResponseDTO("Updated data successfully for id: " + id, body), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable long id) {
        return new ResponseEntity<>(new ResponseDTO("Deleted data successfully for id: " + id, null), HttpStatus.OK);
    }
}
