package com.vcube.Ecommerce_Order_Engine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.services.FraudService;

@RestController
@RequestMapping("/fraud")
@CrossOrigin(origins="http://localhost:4200")
public class FraudController {

    @Autowired
    private FraudService fraudService;

    @GetMapping("/{userId}")
    public String checkFraud(@PathVariable String userId) {
        return fraudService.isFraud(userId)
                ? "Fraud Detected"
                : "Safe User";
    }
}
