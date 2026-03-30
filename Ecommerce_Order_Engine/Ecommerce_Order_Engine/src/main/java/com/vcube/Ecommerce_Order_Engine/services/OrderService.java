package com.vcube.Ecommerce_Order_Engine.services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.Ecommerce_Order_Engine.entity.Cart;
import com.vcube.Ecommerce_Order_Engine.entity.CartItem;
import com.vcube.Ecommerce_Order_Engine.entity.Order;
import com.vcube.Ecommerce_Order_Engine.entity.OrderStatus;
import com.vcube.Ecommerce_Order_Engine.repo.CartRepository;
import com.vcube.Ecommerce_Order_Engine.repo.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private PaymentService paymentService;

    public synchronized Order placeOrder(String userId) {

        Cart cart = cartRepo.findByUserId(userId)
                .orElseThrow();

        Order order = new Order();
        order.setUserId(userId);
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());

        double total = cart.getItems().stream()
                .mapToDouble(i -> i.getQuantity() * 100)
                .sum();

        order.setTotalAmount(total);

        orderRepo.save(order);

        order.setStatus(OrderStatus.PENDING_PAYMENT);

        boolean paymentSuccess = paymentService.processPayment(total);

        if (!paymentSuccess) {
            rollback(cart);
            order.setStatus(OrderStatus.FAILED);
            return orderRepo.save(order);
        }

        for (CartItem item : cart.getItems()) {
            inventoryService.confirmStock(item.getProductId(), item.getQuantity());
        }

        order.setStatus(OrderStatus.PAID);
        cart.getItems().clear();
        cartRepo.save(cart);

        return orderRepo.save(order);
    }

    private void rollback(Cart cart) {
        for (CartItem item : cart.getItems()) {
            inventoryService.releaseStock(item.getProductId(), item.getQuantity());
        }
    }

	public Order cancelOrder(Long orderId) {

    Order order = orderRepo.findById(orderId)
            .orElseThrow();

    if (order.getStatus() == OrderStatus.DELIVERED ||
        order.getStatus() == OrderStatus.CANCELLED) {
        throw new RuntimeException("Cannot cancel this order");
    }

    order.setStatus(OrderStatus.CANCELLED);

    // restore stock logic (simplified)
    return orderRepo.save(order);
}
}
