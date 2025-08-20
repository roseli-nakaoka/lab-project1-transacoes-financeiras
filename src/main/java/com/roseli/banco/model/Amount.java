package com.roseli.banco.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Amount {
    private BigDecimal money = BigDecimal.ZERO;
    private List<Transaction> historyTransaction = new ArrayList<>();

    public void add(BigDecimal value, Transaction transaction) {
        this.money = this.money.add(value);
        this.historyTransaction.add(transaction);
    }

    public void subtract(BigDecimal value, Transaction transaction) {
        this.money = this.money.subtract(value);
        this.historyTransaction.add(transaction);
    }
}
