package com.vcube.Ecommerce_Order_Engine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.utility.EventQueue;

@RestController
@RequestMapping("/events")
@CrossOrigin(origins="http://localhost:4200")
public class EventController {

    @Autowired
    private EventQueue eventQueue;

    @PostMapping("/publish")
    public String publish(@RequestBody String event) {
        eventQueue.publish(event);
        return "Event added";
    }

    @GetMapping("/process")
    public String process() {
        eventQueue.process();
        return "Events processed";
    }
}
