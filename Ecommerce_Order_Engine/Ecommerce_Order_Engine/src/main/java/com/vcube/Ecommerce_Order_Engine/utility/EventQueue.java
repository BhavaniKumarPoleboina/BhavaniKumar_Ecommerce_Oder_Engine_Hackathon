package com.vcube.Ecommerce_Order_Engine.utility;

import java.util.LinkedList;
import java.util.Queue;

import org.springframework.stereotype.Component;

@Component
public class EventQueue {

    private Queue<String> events = new LinkedList<>();

    public void publish(String event) {
        events.add(event);
    }

    public void process() {
        while (!events.isEmpty()) {
            String event = events.poll();
            System.out.println("Processing: " + event);
        }
    }
}
