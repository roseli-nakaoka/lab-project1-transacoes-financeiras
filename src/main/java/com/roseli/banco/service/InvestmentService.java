package com.roseli.banco.service;

import com.roseli.banco.enums.TransactionType;
import com.roseli.banco.exception.AccountNotFoundException;
import com.roseli.banco.exception.InsufficientFundsException;
import com.roseli.banco.model.CheckingAccount;
import com.roseli.banco.model.Investment;
import com.roseli.banco.model.InvestmentAccount;
import com.roseli.banco.repository.AccountRepository;
import com.roseli.banco.repository.InvestmentRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class InvestmentService {

    private final InvestmentRepository investmentRepository;
    private final AccountRepository accountRepository;

    public InvestmentService(InvestmentRepository investmentRepository, AccountRepository accountRepository) {
        this.investmentRepository = investmentRepository;
        this.accountRepository = accountRepository;
    }

    public Investment createInvestmentProduct(String description, BigDecimal taxRate, BigDecimal initialFund) {
        Investment investment = new Investment(description, taxRate, initialFund);
        investmentRepository.saveInvestmentProduct(investment);
        return investment;
    }

    public void openInvestmentAccount(String accountId, long investmentProductId) throws AccountNotFoundException, InsufficientFundsException {
        Optional<CheckingAccount> checkingAccountOpt = accountRepository.findById(accountId);
        if (checkingAccountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta corrente não encontrada.");
        }

        Optional<Investment> investmentOpt = investmentRepository.findInvestmentById(investmentProductId);
        if (investmentOpt.isEmpty()) {
            throw new AccountNotFoundException("Tipo de investimento não encontrado.");
        }

        CheckingAccount checkingAccount = checkingAccountOpt.get();
        Investment investmentProduct = investmentOpt.get();
        BigDecimal initialFund = investmentProduct.getInitialFund();

        // Subtrai da conta corrente
        checkingAccount.subtract(initialFund, TransactionType.INVEST_APPLICATION, "Abertura de investimento");

        // Cria e adiciona o valor na conta de investimento
        InvestmentAccount investmentAccount = new InvestmentAccount(investmentProduct, checkingAccount);
        investmentAccount.add(initialFund, TransactionType.INVEST_APPLICATION, "Aplicação inicial");
        investmentRepository.save(investmentAccount);
        System.out.println("Id do investimento criado: " + investmentAccount.getIdAccount());
    }

    public void applyToExistingInvestment(String checkingAccountId, String investmentAccountId, BigDecimal amount) throws AccountNotFoundException, InsufficientFundsException {
        Optional<CheckingAccount> checkingAccountOpt = accountRepository.findById(checkingAccountId);
        if (checkingAccountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta corrente não encontrada.");
        }

        Optional<InvestmentAccount> investmentAccountOpt = investmentRepository.findById(investmentAccountId);
        if (investmentAccountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta de investimento não encontrada.");
        }

        CheckingAccount checkingAccount = checkingAccountOpt.get();
        InvestmentAccount investmentAccount = investmentAccountOpt.get();

        // Garante que a conta corrente pertence ao mesmo cliente
        if (!investmentAccount.getCheckingAccount().getIdAccount().equals(checkingAccount.getIdAccount())) {
            throw new IllegalArgumentException("Conta de investimento não pertence a esta conta corrente.");
        }

        // Subtrai da conta corrente
        checkingAccount.subtract(amount, TransactionType.INVEST_APPLICATION, "Aplicação adicional em investimento");

        // Adiciona à conta de investimento
        investmentAccount.add(amount, TransactionType.INVEST_APPLICATION, "Aplicação adicional");
    }

    public void redeemTotalInvestment(String investmentAccountId) throws AccountNotFoundException, InsufficientFundsException {
        Optional<InvestmentAccount> investmentAccountOpt = investmentRepository.findById(investmentAccountId);
        if (investmentAccountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta de investimento não encontrada.");
        }

        InvestmentAccount investmentAccount = investmentAccountOpt.get();
        CheckingAccount checkingAccount = investmentAccount.getCheckingAccount();
        BigDecimal totalAmount = investmentAccount.getAmount().getMoney();

        // Adiciona na conta corrente
        checkingAccount.add(totalAmount, TransactionType.INVEST_REDEEM, "Resgate total de investimento");

        // Zera o saldo da conta de investimento
        investmentAccount.subtract(totalAmount, TransactionType.INVEST_REDEEM, "Resgate total");

        // Zera os rendimentos acumulados
        investmentAccount.resetRendimentos();

        // Opcional: remover a conta de investimento do repositório
        // investmentRepository.delete(investmentAccount.getIdAccount());
    }

    public void updateAllInvestments() {
        investmentRepository.findAllInvestmentAccounts().forEach(InvestmentAccount::updateInvestment);
    }

    // Metodo para obter o saldo total de investimentos de um cliente
    public BigDecimal getTotalInvestmentBalance(String checkingAccountId) throws AccountNotFoundException {
        // Encontra todas as contas de investimento associadas a um cliente
        List<InvestmentAccount> accounts = investmentRepository.findByCheckingAccountId(checkingAccountId);

        // Usa Stream para somar os saldos de todas as contas
        return accounts.stream()
                .map(account -> account.getAmount().getMoney())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Ele calcula a soma de todos os rendimentos
    public BigDecimal getTotalInvestmentIncome(String checkingAccountId) {
        List<InvestmentAccount> accounts = investmentRepository.findByCheckingAccountId(checkingAccountId);
        return accounts.stream()
                .map(InvestmentAccount::getRendimentos)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
