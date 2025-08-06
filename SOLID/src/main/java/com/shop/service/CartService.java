package com.shop.service;

import com.shop.model.Cart;
import com.shop.model.Order;
import com.shop.model.Product;

import java.time.LocalDateTime;
import java.util.UUID;

public class CartService {
    private final Cart cart;
    private final ShopService shopService;

    public CartService(ShopService shopService) {
        this.cart = new Cart();
        this.shopService = shopService;
    }

    public void addToCart(String productId) {
        Product product = shopService.findProductById(productId);
        if (product != null) {
            cart.addItem(product);
        }
    }

    public void removeFromCart(String productId) {
        Product product = shopService.findProductById(productId);
        if (product != null) {
            cart.removeItem(product);
        }
    }

    public Cart getCart() {
        return cart;
    }

    public Order checkout() {
        if (cart.getItems().isEmpty()) {
            return null;
        }

        Order order = new Order(
                UUID.randomUUID().toString(),
                cart.getItems(),
                LocalDateTime.now()
        );

        cart.clear();
        return order;
    }
}