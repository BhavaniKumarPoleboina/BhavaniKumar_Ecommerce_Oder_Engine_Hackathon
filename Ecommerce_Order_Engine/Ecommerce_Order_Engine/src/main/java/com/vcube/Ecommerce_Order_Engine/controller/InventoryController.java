package com.vcube.Ecommerce_Order_Engine.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.entity.Product;
import com.vcube.Ecommerce_Order_Engine.repo.ProductRepository;

@RestController
@RequestMapping("/inventory")
@CrossOrigin(origins="http://localhost:4200")
public class InventoryController {

    @Autowired
    private ProductRepository productRepo;

    // Low stock alert
    @GetMapping("/low-stock")
    public List<Product> lowStock() {
        return productRepo.findAll().stream()
                .filter(p -> p.getStock() <= 5)
                .toList();
    }

    // Update stock
    @PutMapping("/update")
    public Product updateStock(@RequestBody Map<String, Object> req) {
        Product p = productRepo.findById((String) req.get("productId"))
                .orElseThrow();

        int newStock = (int) req.get("stock");

        if (newStock < 0) {
            throw new RuntimeException("Stock cannot be negative");
        }

        p.setStock(newStock);
        return productRepo.save(p);
    }
}