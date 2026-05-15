package com.example.redisproducts.product;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    private final AtomicLong sequence = new AtomicLong(3);
    private final Map<Long, Product> products = new ConcurrentHashMap<>();

    public ProductRepository() {
        products.put(1L, new Product(1L, "Docker Deep Dive", "Books", BigDecimal.valueOf(799), 12));
        products.put(2L, new Product(2L, "Redis Practice Kit", "Courses", BigDecimal.valueOf(1499), 8));
        products.put(3L, new Product(3L, "Spring Boot Lab", "Courses", BigDecimal.valueOf(999), 15));
    }

    public Collection<Product> findAll() {
        return products.values();
    }

    public Optional<Product> findById(Long id) {
        simulateSlowDatabase();
        return Optional.ofNullable(products.get(id));
    }

    public Product save(ProductRequest request) {
        Long id = sequence.incrementAndGet();
        Product product = new Product(id, request.name(), request.category(), request.price(), request.stock());
        products.put(id, product);
        return product;
    }

    public Product update(Long id, ProductRequest request) {
        Product product = new Product(id, request.name(), request.category(), request.price(), request.stock());
        products.put(id, product);
        return product;
    }

    public void delete(Long id) {
        products.remove(id);
    }

    private void simulateSlowDatabase() {
        try {
            Thread.sleep(1200);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}
