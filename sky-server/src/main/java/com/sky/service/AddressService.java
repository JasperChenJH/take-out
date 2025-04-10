package com.sky.service;

import com.sky.entity.AddressBook;

import java.util.List;

public interface AddressService {
    void add(AddressBook addressBook);

    List<AddressBook> list();

    AddressBook getById(Long id);

    void update(AddressBook addressBook);

    void delete(Long id);

    AddressBook getDefault();

    void setDefault(AddressBook addressBook);
}
