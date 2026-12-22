package com.audit.exam.part2_task3_stream;

import java.math.BigDecimal;

public class ProductItem {

    private Long id;
    private String name;
    private BigDecimal price;
    private boolean active;

    public ProductItem(Long id, String name, BigDecimal price, boolean active) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public boolean isActive() {
        return active;
    }
}
