package com.example.course.resources;


import com.example.course.entities.Product;
import com.example.course.services.ProductService;
import lombok.Builder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//Controller e Resource é a mesma coisa!!
@RestController
@RequestMapping("/v1/products")
@Builder
public class ProductResource {
    private final ProductService productService;
    public ProductResource(ProductService productService){
        this.productService = productService;
    }
    @GetMapping
    public ResponseEntity<List<Product>> findAll() {
        List<Product> products = productService.findAll();
        return ResponseEntity.ok().body(products);
    }
    @GetMapping(value  = "/{Id}")
    public ResponseEntity<Product> findById(@PathVariable Long Id){
        Product product = productService.findById(Id);
        return ResponseEntity.ok().body(product);
    }
}
