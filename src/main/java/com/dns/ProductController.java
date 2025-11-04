package com.dns;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class ProductController {
    private final ProductRepository productRepository;
    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/api/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @PostMapping("/api/products")
    public Product createProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @GetMapping("/api/products")
    public List<Product> searchProductsByName(@RequestParam(required = false) String name) {
        if (name == null || name.isEmpty()) {
            return productRepository.findAll();
        }
        return productRepository.findByNameContaining(name);
    }

}
