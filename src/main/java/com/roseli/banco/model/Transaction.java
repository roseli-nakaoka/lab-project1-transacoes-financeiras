package com.roseli.banco.model;

import com.roseli.banco.enums.AccountType;
import com.roseli.banco.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Transaction(
        LocalDateTime dateTime,
        TransactionType transactionType,
        String description,
        AccountType accountType,
        BigDecimal amount
) {}
