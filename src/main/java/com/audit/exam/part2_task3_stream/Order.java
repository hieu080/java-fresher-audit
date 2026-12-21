package com.audit.exam.part2_task3_stream;

import java.math.BigDecimal;

public class Order {

    private Long id;
    private String status;
    private BigDecimal amount;

    public Order(Long id, String status, BigDecimal amount) {
        this.id = id;
        this.status = status;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
