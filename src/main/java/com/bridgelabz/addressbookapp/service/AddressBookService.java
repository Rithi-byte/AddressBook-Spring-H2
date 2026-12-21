package com.bridgelabz.addressbookapp.service;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.exception.ContactNotFoundException;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

/*
Ability for the Services Layer to store the AddressBook Data
- Store the data in Memory as a List
- Test GET, GET by ID, POST, PUT to Update by ID, and DELETE using CURL
*/
@Service      // Spring creates one object of this class and injects it where needed
public class AddressBookService implements IAddressBookService {

    // Data is kept in memory, so it is cleared when the app stops.
    // CopyOnWriteArrayList is safe when several requests arrive at the same time
    private final List<AddressBookData> dataList = new CopyOnWriteArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public List<AddressBookData> getAll() {
        return dataList;
    }

    @Override
    public AddressBookData getById(long id) {
        return dataList.stream()
                .filter(data -> data.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ContactNotFoundException(id));      // 404
    }

    @Override
    public AddressBookData create(AddressBookDTO dto) {
        AddressBookData data = new AddressBookData(nextId.getAndIncrement(), dto);
        dataList.add(data);
        return data;
    }

    @Override
    public AddressBookData update(long id, AddressBookDTO dto) {
        AddressBookData data = getById(id);      // 404 if it does not exist
        data.updateData(dto);
        return data;
    }

    @Override
    public void delete(long id) {
        dataList.remove(getById(id));      // 404 if it does not exist
    }
}
