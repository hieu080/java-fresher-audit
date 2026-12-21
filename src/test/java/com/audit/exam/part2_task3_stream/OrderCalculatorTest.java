package com.audit.exam.part2_task3_stream;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderCalculatorTest {

    private final OrderCalculator calculator = new OrderCalculator();

    @Test
    void calculatePaidTotal_shouldSumOnlyPaidOrdersAndIgnoreNullAmounts() {
        List<Order> orders = Arrays.asList(
                new Order(1L, "PAID", new BigDecimal("100.50")),
                new Order(2L, "PENDING", new BigDecimal("500.00")),
                new Order(3L, "PAID", new BigDecimal("200.25")),
                new Order(4L, "PAID", null),
                new Order(5L, null, new BigDecimal("50.00")),
                null
        );

        BigDecimal result = calculator.calculatePaidTotal(orders);
        assertEquals(0, new BigDecimal("300.75").compareTo(result));
    }

    @Test
    void calculatePaidTotal_whenListIsEmptyOrNull_shouldReturnZero() {
        assertEquals(0, BigDecimal.ZERO.compareTo(calculator.calculatePaidTotal(Collections.emptyList())));
        assertEquals(0, BigDecimal.ZERO.compareTo(calculator.calculatePaidTotal(null)));
    }
}
