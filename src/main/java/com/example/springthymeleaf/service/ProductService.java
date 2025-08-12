package com.example.springthymeleaf.service;

import com.example.springthymeleaf.Model.Product;
import com.example.springthymeleaf.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public void addProduct(Product product) {
        repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }
}
