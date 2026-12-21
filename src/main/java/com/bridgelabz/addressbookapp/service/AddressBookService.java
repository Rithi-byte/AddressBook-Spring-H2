package com.bridgelabz.addressbookapp.service;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.exception.AddressBookException;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/*
Ability to throw User Friendly Errors in case Address Book Id is not found in Address Book App
- Define a Custom Exception and throw it when the Id is passed as parameter
- Handle such Exceptions in @ExceptionHandler method for AddressBookException class
*/
@Slf4j        // Lombok adds: private static final Logger log
@Service      // Spring creates one object of this class and injects it where needed
public class AddressBookService implements IAddressBookService {

    // Data is kept in memory, so it is cleared when the app stops.
    // CopyOnWriteArrayList is safe when several requests arrive at the same time
    private final List<AddressBookData> dataList = new CopyOnWriteArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public List<AddressBookData> getAll() {
        log.debug("Returning {} records", dataList.size());
        return dataList;
    }

    @Override
    public AddressBookData getById(long id) {
        return dataList.stream()
                .filter(data -> data.getId() == id)
                .findFirst()
                .orElseThrow(() -> new AddressBookException("Contact with id " + id + " not found"));
    }

    @Override
    public AddressBookData create(AddressBookDTO dto) {
        AddressBookData data = new AddressBookData(nextId.getAndIncrement(), dto);
        dataList.add(data);
        log.debug("Added data with id {}: {}", data.getId(), data);
        return data;
    }

    @Override
    public AddressBookData update(long id, AddressBookDTO dto) {
        AddressBookData data = getById(id);      // error if it does not exist
        data.updateData(dto);
        log.debug("Updated data with id {}: {}", id, data);
        return data;
    }

    @Override
    public void delete(long id) {
        dataList.remove(getById(id));      // error if it does not exist
        log.debug("Deleted data with id {}", id);
    }
}
