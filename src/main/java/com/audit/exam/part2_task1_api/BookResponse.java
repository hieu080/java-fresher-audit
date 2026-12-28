package com.audit.exam.part2_task1_api;

import jakarta.persistence.Column;

import java.math.BigDecimal;

public record BookResponse(
        Long id,
        String title,
        String authorName,
        BigDecimal price,
        boolean available
) {
}
