package com.hrsystem.model;

import java.math.BigDecimal;

public class Invoice implements Payable {

    private Long id;
    private static Long nextId = 1L;
    private BigDecimal amount;

    public Long getId() {
        return id;
    }

    public Invoice() {
        this.id = nextId++;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invoice amount cannot be null or negative.");
        }
        this.amount = amount;
    }

    @Override
    public BigDecimal calculateAmount() {
        return amount;
    }
}