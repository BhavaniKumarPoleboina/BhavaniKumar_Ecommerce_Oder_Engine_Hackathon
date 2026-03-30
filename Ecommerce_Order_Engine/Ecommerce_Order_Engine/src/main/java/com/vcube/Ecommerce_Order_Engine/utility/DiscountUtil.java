package com.vcube.Ecommerce_Order_Engine.utility;

public class DiscountUtil {

    public static double applyDiscount(double total, int qty, String coupon) {

        if (total > 1000) total *= 0.9;

        if (qty > 3) total *= 0.95;

        if ("SAVE10".equals(coupon)) total *= 0.9;

        if ("FLAT200".equals(coupon)) total -= 200;

        return Math.max(total, 0);
    }
}