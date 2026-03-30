package com.vcube.Ecommerce_Order_Engine.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.entity.Cart;
import com.vcube.Ecommerce_Order_Engine.repo.CartRepository;
import com.vcube.Ecommerce_Order_Engine.services.CartService;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins="http://localhost:4200")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private CartRepository cartRepo;

    // Add to cart
    @PostMapping("/add")
    public Cart addToCart(@RequestBody Map<String, Object> req) {
        return cartService.addToCart(
                (String) req.get("userId"),
                (String) req.get("productId"),
                (int) req.get("qty")
        );
    }

    // Remove item
    @DeleteMapping("/remove")
    public Cart removeFromCart(@RequestBody Map<String, Object> req) {
        return cartService.removeFromCart(
                (String) req.get("userId"),
                (String) req.get("productId")
        );
    }

    // Update quantity
    @PutMapping("/update")
    public Cart updateQty(@RequestBody Map<String, Object> req) {
        return cartService.updateQuantity(
                (String) req.get("userId"),
                (String) req.get("productId"),
                (int) req.get("qty")
        );
    }

    // View cart
    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable String userId) {
        return cartRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
    }
}
