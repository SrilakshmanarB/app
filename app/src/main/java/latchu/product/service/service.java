package latchu.product.service;

import latchu.product.entity.Product;
import latchu.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


@Service
public class service implements ServiceInterface {

    private ProductRepository repository;

    @Override
    public List<Product> getall() {
        return repository.findAll();
    }

    @Override
    public Product get(int id) {
       return repository.findById(id).orElseThrow(()->
        {throw new RuntimeException("The given id not found");});
    }

    @Override
    public Product update(int id, Product pro) {
        Product existence=repository.findById(id).orElseThrow(()->
        {throw new RuntimeException("The given id not found");});

        existence.setProductName(pro.getProductName());
        existence.setProductPrice(pro.getProductPrice());
        existence.setProductQuantity(pro.getProductQuantity());

        return repository.save(existence);
    }

}
