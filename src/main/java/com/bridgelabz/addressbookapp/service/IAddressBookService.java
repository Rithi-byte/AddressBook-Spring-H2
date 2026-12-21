package com.bridgelabz.addressbookapp.service;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import java.util.List;

// What the service can do; the controller only knows this interface
public interface IAddressBookService {
    List<AddressBookData> getAll();

    AddressBookData getById(long id);

    AddressBookData create(AddressBookDTO dto);

    AddressBookData update(long id, AddressBookDTO dto);

    void delete(long id);
}
