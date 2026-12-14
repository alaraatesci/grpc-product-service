package com.example.product.repository;

import com.example.product.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(Product.newBuilder()
                .setProductId(101)
                .setName("Wireless Headphones")
                .setDescription("Bluetooth over-ear headphones")
                .setPrice(129.99)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(102)
                .setName("Mechanical Keyboard")
                .setDescription("RGB mechanical keyboard")
                .setPrice(89.99)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.3f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(103)
                .setName("Java Programming Book")
                .setDescription("Practical Java programming guide")
                .setPrice(39.99)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.7f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(104)
                .setName("Distributed Systems")
                .setDescription("Introduction to distributed systems")
                .setPrice(54.99)
                .setAvailable(false)
                .setCategory("Books")
                .setRating(4.4f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(105)
                .setName("Smart Lamp")
                .setDescription("Wi-Fi enabled smart home lamp")
                .setPrice(49.99)
                .setAvailable(true)
                .setCategory("Home")
                .setRating(4.2f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(106)
                .setName("Coffee Maker")
                .setDescription("Automatic coffee maker")
                .setPrice(79.99)
                .setAvailable(false)
                .setCategory("Home")
                .setRating(4.1f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(107)
                .setName("Travel Backpack")
                .setDescription("Water-resistant travel backpack")
                .setPrice(59.99)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.6f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(108)
                .setName("Phone Stand")
                .setDescription("Adjustable desktop phone stand")
                .setPrice(19.99)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.0f)
                .build());
    }

    public Optional<Product> findById(int productId) {
        return products.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst();
    }

    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    public List<Product> findAvailable() {
        return products.stream()
                .filter(Product::getAvailable)
                .toList();
    }
}
