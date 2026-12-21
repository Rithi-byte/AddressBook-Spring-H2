package com.bridgelabz.addressbookapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)      // sends 404 when this is thrown
public class ContactNotFoundException extends RuntimeException {
    public ContactNotFoundException(long id) {
        super("Contact not found with id " + id);
    }
}
