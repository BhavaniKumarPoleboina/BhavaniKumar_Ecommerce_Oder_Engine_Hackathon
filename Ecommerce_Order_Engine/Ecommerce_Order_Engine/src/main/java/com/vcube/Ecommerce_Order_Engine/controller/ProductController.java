package com.vcube.Ecommerce_Order_Engine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.entity.Product;
import com.vcube.Ecommerce_Order_Engine.repo.ProductRepository;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins="http://localhost:4200")

public class ProductController {

    @Autowired
    private ProductRepository repo;

    @PostMapping
    public Product add(@RequestBody Product p) {
        if (repo.existsById(p.getProductId())) {
            throw new RuntimeException("Duplicate product");
        }
        return repo.save(p);
    }

    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }
}
