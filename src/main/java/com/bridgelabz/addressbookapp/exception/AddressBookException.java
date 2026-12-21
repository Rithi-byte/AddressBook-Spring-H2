package com.bridgelabz.addressbookapp.exception;

// Thrown when no Contact has the given id; handled in AddressBookExceptionHandler
public class AddressBookException extends RuntimeException {
    public AddressBookException(String message) {
        super(message);
    }
}
