package com.manu.simplecrud.services;

import com.manu.simplecrud.entities.Product;
import com.manu.simplecrud.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {


    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    @Override
    public List<Product> findAllProduct() {
        return productRepository.findAll() ;
    }
    @Override
    public Product findProduct(UUID id){
        return productRepository.findById(id).orElseThrow(()-> new RuntimeException("Not found"));

    }
    @Override
    public Product saveProduct(Product product){
        return productRepository.save(product);
    }
    @Override
    public Product updateProduct(UUID id, Product product){
        Product existingProduct = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Not Found"));
        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        productRepository.save(existingProduct);
        return existingProduct;
    }

    @Override
    public Product deleteProduct(UUID id){
        Product existingProduct = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Not Found"));
        productRepository.deleteById(id);
        return existingProduct;
    }
}
