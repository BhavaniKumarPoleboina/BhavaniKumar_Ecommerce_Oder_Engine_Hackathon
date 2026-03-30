package com.vcube.Ecommerce_Order_Engine.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class FraudService {

    private Map<String, List<Long>> userOrders = new HashMap<>();

    public boolean isFraud(String userId) {
        long now = System.currentTimeMillis();

        userOrders.putIfAbsent(userId, new ArrayList<>());
        userOrders.get(userId).add(now);

        return userOrders.get(userId).stream()
                .filter(t -> now - t < 60000)
                .count() > 3;
    }
}
