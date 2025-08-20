package com.roseli.banco.util;

import com.roseli.banco.exception.InvalidInputException;

import java.math.BigDecimal;

public class Validator {

    public static void validateAccountId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidInputException("ID da conta não pode ser vazio.");
        }
    }

    public static void validateCpf(String cpf) {
        if (cpf == null || !cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")) {
            throw new InvalidInputException("CPF inválido. Use o formato: 000.000.000-00");
        }
    }

    public static void validateAmount(String amountStr) {
        try {
            BigDecimal amount = new BigDecimal(amountStr);
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new InvalidInputException("Valor deve ser maior que zero.");
            }
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Valor inválido. Use um formato numérico.");
        }
    }
}
