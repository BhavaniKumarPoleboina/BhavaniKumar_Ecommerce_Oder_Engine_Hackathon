package com.vcube.Ecommerce_Order_Engine.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.Ecommerce_Order_Engine.entity.Cart;
import com.vcube.Ecommerce_Order_Engine.entity.CartItem;
import com.vcube.Ecommerce_Order_Engine.repo.CartRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private InventoryService inventoryService;

    public Cart addToCart(String userId, String productId, int qty) {
        Cart cart = cartRepo.findByUserId(userId)
                .orElse(new Cart());

        if (!inventoryService.reserveStock(productId, qty)) {
            throw new RuntimeException("Stock not available");
        }

        CartItem item = new CartItem();
        item.setProductId(productId);
        item.setQuantity(qty);

        cart.getItems().add(item);
        cart.setUserId(userId);

        return cartRepo.save(cart);
    }

	public Cart updateQuantity(String string, String string2, int i) {
		// TODO Auto-generated method stub
		return null;
	}

	public Cart removeFromCart(String string, String string2) {
		// TODO Auto-generated method stub
		return null;
	}
}
