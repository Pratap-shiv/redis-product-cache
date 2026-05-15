package com.example.redisproducts.product;

import java.io.Serializable;
import java.math.BigDecimal;

public record Product(
        Long id,
        String name,
        String category,
        BigDecimal price,
        int stock
) implements Serializable {
}
