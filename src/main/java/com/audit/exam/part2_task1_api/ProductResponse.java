package com.audit.exam.part2_task1_api;

import java.math.BigDecimal;

public record ProductResponse(
        String sku,
        String name,
        BigDecimal price,
        BigDecimal costPrice,
        int stock,
        boolean active,
        Long categoryId
) {
}
