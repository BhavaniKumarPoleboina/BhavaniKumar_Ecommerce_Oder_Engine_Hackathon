package com.vcube.Ecommerce_Order_Engine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.entity.Order;
import com.vcube.Ecommerce_Order_Engine.entity.OrderStatus;
import com.vcube.Ecommerce_Order_Engine.repo.OrderRepository;
import com.vcube.Ecommerce_Order_Engine.services.OrderService;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins="http://localhost:4200")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepo;

    // Place order
    @PostMapping("/place/{userId}")
    public Order placeOrder(@PathVariable String userId) {
        return orderService.placeOrder(userId);
    }

    // Get all orders
    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    // Get by ID
    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // Filter orders
    @GetMapping("/status/{status}")
    public List<Order> getByStatus(@PathVariable OrderStatus status) {
        return orderRepo.findAll().stream()
                .filter(o -> o.getStatus() == status)
                .toList();
    }

    // Cancel order
    @PostMapping("/cancel/{id}")
    public Order cancelOrder(@PathVariable Long id) {
        return orderService.cancelOrder(id);
    }
}
