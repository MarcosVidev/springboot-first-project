package com.example.course.services;

import com.example.course.entities.Product;
import com.example.course.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;}
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    public Product findById(Long Id){
        Optional<Product> product = productRepository.findById(Id);
        return product.get();
    }
}
