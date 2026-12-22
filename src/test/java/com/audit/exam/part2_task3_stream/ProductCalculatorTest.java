package com.audit.exam.part2_task3_stream;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductCalculatorTest {

    private final ProductCalculator calculator = new ProductCalculator();

    @Test
    void getActiveProductNamesUpperCase_shouldFilterAndTransformSafely() {
        List<ProductItem> products = Arrays.asList(
                new ProductItem(1L, "Keyboard", new BigDecimal("150000"), true),
                new ProductItem(2L, "Mouse", new BigDecimal("80000"), false),
                new ProductItem(3L, "Free Gift", BigDecimal.ZERO, true),
                new ProductItem(4L, "Broken Price", null, true),
                new ProductItem(5L, null, new BigDecimal("50000"), true),
                new ProductItem(6L, "Monitor", new BigDecimal("3000000"), true),
                null
        );

        List<String> result = calculator.getActiveProductNamesUpperCase(products);
        assertEquals(Arrays.asList("KEYBOARD", "MONITOR"), result);
    }

    @Test
    void getActiveProductNamesUpperCase_whenListIsEmptyOrNull_shouldReturnEmptyList() {
        assertEquals(Collections.emptyList(), calculator.getActiveProductNamesUpperCase(Collections.emptyList()));
        assertEquals(Collections.emptyList(), calculator.getActiveProductNamesUpperCase(null));
    }
}
