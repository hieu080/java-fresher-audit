package com.audit.exam.part2_task1_api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record BookRequest(
        @NotBlank(message = "Title not blank")
        String title,
        @NotBlank(message = "authorName not blank")
        String authorName,
        @NotNull
        @Positive(message = "Price khong duoc nho hon 0")
        BigDecimal price,
        boolean available
) {
}
