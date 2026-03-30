package com.vcube.Ecommerce_Order_Engine.services;

import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public boolean processPayment(double amount) {
        return new Random().nextBoolean(); // simulate success/failure
    }
}