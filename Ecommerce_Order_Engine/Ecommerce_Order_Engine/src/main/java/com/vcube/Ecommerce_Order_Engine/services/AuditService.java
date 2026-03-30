package com.vcube.Ecommerce_Order_Engine.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

@Service
public class AuditService {

    public void log(String message) {
        System.out.println(LocalDateTime.now() + " " + message);
    }
}
