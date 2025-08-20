package com.roseli.banco.model;

import com.roseli.banco.enums.AccountType;
import com.roseli.banco.enums.TransactionType;
import com.roseli.banco.exception.InsufficientFundsException;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter

public abstract class Account {
    protected String idAccount;
    protected Amount amount;
    protected AccountType accountType;

    public Account(AccountType accountType) {
        this.idAccount = UUID.randomUUID().toString();
        this.amount = new Amount();
        this.accountType = accountType;
    }

    public void add(BigDecimal value, TransactionType type, String description) {
        Transaction transaction = new Transaction(LocalDateTime.now(),type, description, this.accountType, value);
        this.amount.add(value, transaction);
    }

    public void subtract(BigDecimal value, TransactionType type, String description) throws InsufficientFundsException {
        if (this.amount.getMoney().compareTo(value) < 0) {
            throw new InsufficientFundsException("Saldo insuficiente.");
        }
        Transaction transaction = new Transaction(LocalDateTime.now(),type, description, this.accountType, value);
        this.amount.subtract(value, transaction);
    }

    public List<Transaction> getHistory() {
        return this.amount.getHistoryTransaction();
    }
}