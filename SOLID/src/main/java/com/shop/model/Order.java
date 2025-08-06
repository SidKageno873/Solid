package com.shop.model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private final String id;
    private final List<Product> items;
    private final LocalDateTime orderDate;
    private final double total;

    public Order(String id, List<Product> items, LocalDateTime orderDate) {
        this.id = id;
        this.items = List.copyOf(items);
        this.orderDate = orderDate;
        this.total = items.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public String getId() {
        return id;
    }

    public List<Product> getItems() {
        return items;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return String.format("Order #%s (%s) - Total: $%.2f", id, orderDate, total);
    }
}