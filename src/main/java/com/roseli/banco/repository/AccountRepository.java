package com.roseli.banco.repository;

import com.roseli.banco.model.CheckingAccount;

import java.util.*;

public class AccountRepository {
    private final Map<String, CheckingAccount> accounts = new HashMap<>();
    private final Map<String, String> pixKeys = new HashMap<>();

    public void save(CheckingAccount account) {
        accounts.put(account.getIdAccount(), account);
        if (account.getPixKey() != null && !account.getPixKey().isEmpty()) {
            pixKeys.put(account.getPixKey(), account.getIdAccount());
        }
    }

    public Optional<CheckingAccount> findById(String id) {
        return Optional.ofNullable(accounts.get(id));
    }

    public Optional<CheckingAccount> findByPixKey(String pixKey) {
        String accountId = pixKeys.get(pixKey);
        return findById(accountId);
    }

    public List<CheckingAccount> findAll() {
        return new ArrayList<>(accounts.values());
    }
}
