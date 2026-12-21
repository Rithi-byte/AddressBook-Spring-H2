package com.bridgelabz.addressbookapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
Create a Address Book Spring Project to cater to REST Request from Address Book UI
*/
@SpringBootApplication      // scans com.bridgelabz.addressbookapp and its sub-packages
public class AddressBookAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(AddressBookAppApplication.class, args);   // starts Tomcat on port 8080
    }
}
