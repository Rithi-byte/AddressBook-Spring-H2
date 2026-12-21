package com.bridgelabz.addressbookapp.service;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import java.util.List;
import org.springframework.stereotype.Service;

/*
Introducing Services Layer in AddressBook App
- The Services Layer manages the Model, not the Controller
- Use Autowired Annotation to inject the Services Object into the Controller
*/
@Service      // Spring creates one object of this class and injects it where needed
public class AddressBookService implements IAddressBookService {

    @Override
    public List<AddressBookData> getAll() {
        return List.of(new AddressBookData(1, new AddressBookDTO("Lisa", "Mumbai")));
    }

    @Override
    public AddressBookData getById(long id) {
        return new AddressBookData(id, new AddressBookDTO("Lisa", "Mumbai"));
    }

    @Override
    public AddressBookData create(AddressBookDTO dto) {
        return new AddressBookData(1, dto);      // not stored yet
    }

    @Override
    public AddressBookData update(long id, AddressBookDTO dto) {
        return new AddressBookData(id, dto);     // not stored yet
    }

    @Override
    public void delete(long id) {
        // nothing is stored yet, so nothing to delete
    }
}
