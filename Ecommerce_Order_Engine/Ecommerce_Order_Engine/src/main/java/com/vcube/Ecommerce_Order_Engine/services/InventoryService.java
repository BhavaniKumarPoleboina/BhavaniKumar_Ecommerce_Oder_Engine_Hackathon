package com.vcube.Ecommerce_Order_Engine.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.Ecommerce_Order_Engine.entity.Product;
import com.vcube.Ecommerce_Order_Engine.repo.ProductRepository;

@Service
public class InventoryService {

    @Autowired
    private ProductRepository productRepo;

    public synchronized boolean reserveStock(String productId, int qty) {
        Product p = productRepo.findById(productId).orElseThrow();

        if (p.getStock() - p.getReservedStock() >= qty) {
            p.setReservedStock(p.getReservedStock() + qty);
            productRepo.save(p);
            return true;
        }
        return false;
    }

    public void releaseStock(String productId, int qty) {
        Product p = productRepo.findById(productId).orElseThrow();
        p.setReservedStock(p.getReservedStock() - qty);
        productRepo.save(p);
    }

    public void confirmStock(String productId, int qty) {
        Product p = productRepo.findById(productId).orElseThrow();
        p.setStock(p.getStock() - qty);
        p.setReservedStock(p.getReservedStock() - qty);
        productRepo.save(p);
    }
}