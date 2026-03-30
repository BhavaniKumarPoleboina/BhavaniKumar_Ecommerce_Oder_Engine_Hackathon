package com.vcube.Ecommerce_Order_Engine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.services.AuditService;

@RestController
@RequestMapping("/logs")
@CrossOrigin(origins="http://localhost:4200")
public class LogController {

    @Autowired
    private AuditService auditService;

    @PostMapping
    public String log(@RequestBody String message) {
        auditService.log(message);
        return "Logged";
    }
}
