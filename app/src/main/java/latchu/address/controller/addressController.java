package latchu.address.controller;

import latchu.address.entity.Address;
import latchu.address.service.serviceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class addressController {

    @Autowired
    private serviceInterface service;


@GetMapping("/alladdress")
    public List<Address> getAll(){
return service.getAll();
    }

    @GetMapping("/address/{id}")
    public Address get(@PathVariable int id){
    return service.get(id);
    }

    @PostMapping("/saveAddress")
    public Address save(@RequestBody Address address) {
        return service.create(address);
    }

    @PutMapping("/updateAddress/{id}")
            public Address update(@PathVariable int id,@RequestBody Address address){
        return service.update(id,address);

        }


}
