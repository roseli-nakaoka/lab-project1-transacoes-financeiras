package com.roseli.banco.repository;

import com.roseli.banco.model.Investment;
import com.roseli.banco.model.InvestmentAccount;

import java.util.*;
import java.util.stream.Collectors;

public class InvestmentRepository {
    private final Map<Long, Investment> investments = new HashMap<>();
    private final Map<String, InvestmentAccount> investmentAccounts = new HashMap<>();

    public void saveInvestmentProduct(Investment investment) {
        investments.put(investment.getId(), investment);
    }

    public void save(InvestmentAccount investmentAccount) {
        investmentAccounts.put(investmentAccount.getIdAccount(), investmentAccount);
    }

    public Optional<Investment> findInvestmentById(long id) {
        return Optional.ofNullable(investments.get(id));
    }

    public Optional<InvestmentAccount> findById(String id) {
        return Optional.ofNullable(investmentAccounts.get(id));
    }

    public List<Investment> findAllInvestments() {
        return new ArrayList<>(investments.values());
    }

    public List<InvestmentAccount> findAllInvestmentAccounts() {
        return new ArrayList<>(investmentAccounts.values());
    }

    public List<InvestmentAccount> findByCheckingAccountId(String checkingAccountId) {
        return investmentAccounts.values().stream()
                .filter(invAccount -> invAccount.getCheckingAccount().getIdAccount().equals(checkingAccountId))
                .collect(Collectors.toList());
    }
}
