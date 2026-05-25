package latchu.product.service;

import latchu.product.entity.Product;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ServiceInterface {
    
    List<Product> getall();

    Product get(int id);

    Product update(int id,  Product pro);
}
