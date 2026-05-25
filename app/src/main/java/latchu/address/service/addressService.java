package latchu.address.service;

import latchu.address.entity.Address;
import latchu.address.repository.AddressRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class addressService implements serviceInterface {

    private AddressRepository repository;


    @Override
    public List<Address> getAll() {
        return repository.findAll();
    }

    @Override
    public Address get(int id) {
        return repository.findById(id).orElseThrow(()->
        {throw new RuntimeException("The given id not found");});
    }

    @Override
    public Address create(Address address) {
        Address a=new Address();

        a.setDoorNo(a.getDoorNo());
        a.setStreet(a.getStreet());
        a.setDistrict(a.getDistrict());
        a.setPincode(a.getPincode());

        return repository.save(a);
    }

    @Override
    public Address update(int id, Address address) {
        Address existense=repository.findById(id).orElseThrow(()->
        {throw new RuntimeException("The given id not found");});

        existense.setDoorNo(address.getDoorNo());
        existense.setStreet(address.getStreet());
        existense.setDistrict(address.getDistrict());
        existense.setPincode(address.getPincode());

        return repository.save(existense);
    }


}
