package latchu.product.controller;

import latchu.product.entity.Product;
import latchu.product.service.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
   private ServiceInterface service;

    @GetMapping("/products")
    public List<Product> getall(){
        return service.getall();
    }

    @GetMapping("/product/{id}")
    public Product get(@PathVariable int id){
        return service.get(id);
    }

    @PutMapping("/update/{id}")
    public Product update(@PathVariable int id, @RequestBody Product pro){
        return service.update(id,pro);
    }




}
