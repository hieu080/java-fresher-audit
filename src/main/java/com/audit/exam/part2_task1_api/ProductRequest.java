package com.audit.exam.part2_task1_api;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message = "Sku not blank")
        String sku,
        @NotBlank(message = "Name not blank")
        String name,
        @Min(value = 1000, message = "Price lon hon 1000")
        @Positive
        @NotNull
        BigDecimal price,
        @Positive
        @NotNull
        @Min(value = 1000, message = "CostPrice lon hon 1000")
        BigDecimal costPrice
) {
}
