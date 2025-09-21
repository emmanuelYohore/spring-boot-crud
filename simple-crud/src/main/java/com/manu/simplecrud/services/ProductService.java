package com.manu.simplecrud.services;

import com.manu.simplecrud.entities.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


public interface ProductService {

    List<Product> findAllProduct();
    Product findProduct(UUID id);
    Product saveProduct(Product product);

    Product updateProduct(UUID id, Product product);

    Product deleteProduct(UUID id);

}
