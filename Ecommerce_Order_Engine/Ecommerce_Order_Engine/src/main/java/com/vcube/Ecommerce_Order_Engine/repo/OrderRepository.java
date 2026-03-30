package com.vcube.Ecommerce_Order_Engine.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.Ecommerce_Order_Engine.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
	

}
