package com.vcube.Ecommerce_Order_Engine.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class CartItem {
    @Id
    @GeneratedValue
    private Long id;

    private String productId;
    private int quantity;
}
