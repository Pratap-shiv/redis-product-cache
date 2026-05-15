package com.example.redisproducts.product;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ProductServiceTest {

    private final ProductService productService = new ProductService(new ProductRepository());

    @Test
    void createsProduct() {
        ProductRequest request = new ProductRequest("Redis Notes", "Books", BigDecimal.valueOf(499), 20);

        Product product = productService.create(request);

        assertThat(product.id()).isGreaterThan(3);
        assertThat(product.name()).isEqualTo("Redis Notes");
    }

    @Test
    void throwsWhenProductIsMissing() {
        assertThatThrownBy(() -> productService.findById(999L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("999");
    }
}
