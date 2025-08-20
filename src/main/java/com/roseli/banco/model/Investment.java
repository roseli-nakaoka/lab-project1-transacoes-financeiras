package com.roseli.banco.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

@Getter
@Setter
@ToString

public class Investment {

    private static final AtomicLong counter = new AtomicLong(0);
    private long id;
    private String description;
    private BigDecimal taxRate;
    private BigDecimal initialFund;

    public Investment(String description, BigDecimal taxRate, BigDecimal initialFund) {
        this.id = counter.incrementAndGet();
        this.description = description;
        this.taxRate = taxRate;
        this.initialFund = initialFund;
    }
}
