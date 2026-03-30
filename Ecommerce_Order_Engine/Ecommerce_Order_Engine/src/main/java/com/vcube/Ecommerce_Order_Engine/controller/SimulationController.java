package com.vcube.Ecommerce_Order_Engine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.services.CartService;
import com.vcube.Ecommerce_Order_Engine.services.OrderService;

@RestController
@RequestMapping("/simulate")
@CrossOrigin(origins="http://localhost:4200")
public class SimulationController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    // Simulate concurrent users
    @GetMapping("/concurrent")
    public String simulateConcurrency() {

        Runnable userA = () -> {
            cartService.addToCart("USER_A", "P1", 5);
        };

        Runnable userB = () -> {
            cartService.addToCart("USER_B", "P1", 5);
        };

        new Thread(userA).start();
        new Thread(userB).start();

        return "Concurrency simulation started";
    }

    // Trigger failure mode
    @GetMapping("/failure")
    public String simulateFailure() {
        throw new RuntimeException("Simulated system failure");
    }
}
