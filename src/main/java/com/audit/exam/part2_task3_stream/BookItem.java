package com.audit.exam.part2_task3_stream;

import java.math.BigDecimal;

public class BookItem {

    private Long id;
    private String title;
    private BigDecimal price;
    private boolean available;

    public BookItem(Long id, String title, BigDecimal price, boolean available) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }
}
