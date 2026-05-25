package latchu.address.service;

import latchu.address.entity.Address;

import java.util.List;

public interface serviceInterface {

    List<Address> getAll();

    Address get(int id);

    Address create(Address address);


    Address update(int id, Address address);
}
