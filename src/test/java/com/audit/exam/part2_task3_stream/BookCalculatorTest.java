package com.audit.exam.part2_task3_stream;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookCalculatorTest {

    private final BookCalculator calculator = new BookCalculator();

    @Test
    void getAvailableBookTitles_shouldFilterAvailableBooksAndIgnoreNulls() {
        List<BookItem> books = Arrays.asList(
                new BookItem(1L, "Clean Code", new BigDecimal("350000"), true),
                new BookItem(2L, "Clean Architecture", new BigDecimal("380000"), false),
                new BookItem(3L, null, new BigDecimal("120000"), true),
                new BookItem(4L, "Effective Java", new BigDecimal("420000"), true),
                null
        );

        List<String> result = calculator.getAvailableBookTitles(books);
        assertEquals(Arrays.asList("Clean Code", "Effective Java"), result);
    }

    @Test
    void getAvailableBookTitles_whenListIsEmptyOrNull_shouldReturnEmptyList() {
        assertEquals(Collections.emptyList(), calculator.getAvailableBookTitles(Collections.emptyList()));
        assertEquals(Collections.emptyList(), calculator.getAvailableBookTitles(null));
    }
}
