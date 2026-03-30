package com.vcube.Ecommerce_Order_Engine.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.services.PaymentService;

@RestController
@RequestMapping("/payment")
@CrossOrigin(origins="http://localhost:4200")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/pay")
    public String pay(@RequestBody Map<String, Double> req) {

        boolean result = paymentService.processPayment(req.get("amount"));

        return result ? "Payment Success" : "Payment Failed";
    }
}
