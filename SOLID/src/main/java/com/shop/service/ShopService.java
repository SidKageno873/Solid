package com.shop.service;

import com.shop.model.Product;
import java.util.ArrayList;
import java.util.List;

public class ShopService {
    private final List<Product> availableProducts;

    public ShopService() {
        this.availableProducts = new ArrayList<>();
        initializeProducts();
    }

    private void initializeProducts() {
        availableProducts.add(new Product("1", "Ноутбук", 999.99));
        availableProducts.add(new Product("2", "Смартфон", 699.99));
        availableProducts.add(new Product("3", "Наушники", 149.99));
        availableProducts.add(new Product("4", "Клавиатура", 59.99));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(availableProducts);
    }

    public Product findProductById(String id) {
        return availableProducts.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}