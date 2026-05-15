package com.example.redisproducts.product;

import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll().stream()
                .sorted((left, right) -> left.id().compareTo(right.id()))
                .toList();
    }

    @Cacheable(cacheNames = "products", key = "#id")
    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product create(ProductRequest request) {
        return productRepository.save(request);
    }

    @CachePut(cacheNames = "products", key = "#id")
    public Product update(Long id, ProductRequest request) {
        ensureExists(id);
        return productRepository.update(id, request);
    }

    @CacheEvict(cacheNames = "products", key = "#id")
    public void delete(Long id) {
        ensureExists(id);
        productRepository.delete(id);
    }

    @CacheEvict(cacheNames = "products", allEntries = true)
    public void clearCache() {
    }

    private void ensureExists(Long id) {
        productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
