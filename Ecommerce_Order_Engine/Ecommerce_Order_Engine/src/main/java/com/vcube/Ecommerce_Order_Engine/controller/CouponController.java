package com.vcube.Ecommerce_Order_Engine.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Ecommerce_Order_Engine.utility.DiscountUtil;

@RestController
@RequestMapping("/coupon")
@CrossOrigin(origins="http://localhost:4200")
public class CouponController {

    @PostMapping("/apply")
    public Map<String, Double> apply(@RequestBody Map<String, Object> req) {

        double total = (double) req.get("total");
        int qty = (int) req.get("qty");
        String coupon = (String) req.get("coupon");

        double finalAmount = DiscountUtil.applyDiscount(total, qty, coupon);

        return Map.of("finalAmount", finalAmount);
    }
}
