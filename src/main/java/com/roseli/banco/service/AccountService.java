package com.roseli.banco.service;

import com.roseli.banco.enums.TransactionType;
import com.roseli.banco.exception.AccountNotFoundException;
import com.roseli.banco.exception.InsufficientFundsException;
import com.roseli.banco.exception.PixKeyAlreadyExistsException;
import com.roseli.banco.model.CheckingAccount;
import com.roseli.banco.model.Client;
import com.roseli.banco.repository.AccountRepository;

import java.math.BigDecimal;
import java.util.Optional;

public class AccountService {
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void createAccount(Client client, String pixKey, BigDecimal initialDeposit) {
        CheckingAccount account = new CheckingAccount(client, pixKey);
        account.add(initialDeposit, TransactionType.DEPOSIT, "Depósito inicial");
        accountRepository.save(account);
        System.out.println("Conta criada com ID: " + account.getIdAccount());
    }

    public void addPixKey(String accountId, String newPixKey) throws AccountNotFoundException, PixKeyAlreadyExistsException {

        Optional<CheckingAccount> accountOpt = accountRepository.findById(accountId);
        if (accountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta não encontrada.");
        }
        accountOpt.get().setPixKey(newPixKey);

        // 1. Verifica se a conta existe
        accountOpt = accountRepository.findById(accountId);
        if (accountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta não encontrada.");
        }
        // 2. Verifica se a chave Pix já existe no sistema
        Optional<CheckingAccount> existingAccountWithKey = accountRepository.findByPixKey(newPixKey);
        if (existingAccountWithKey.isPresent()) {
            throw new PixKeyAlreadyExistsException("A chave Pix '" + newPixKey + "' já está em uso.");
        }
        // 3. Se a chave for única, associa a nova chave à conta
        CheckingAccount account = accountOpt.get();
        account.setPixKey(newPixKey);
        // 4. Atualizar para salvar o novo mapeamento
        accountRepository.save(account);
    }

    public void deposit(String accountId, BigDecimal amount) throws AccountNotFoundException {
        Optional<CheckingAccount> accountOpt = accountRepository.findById(accountId);
        if (accountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta não encontrada: " + accountId);
        }
        accountOpt.get().add(amount, TransactionType.DEPOSIT, "Depósito de valor " + amount);
    }

    public void withdrawal(String accountId, BigDecimal amount) throws AccountNotFoundException, InsufficientFundsException {
        Optional<CheckingAccount> accountOpt = accountRepository.findById(accountId);
        if (accountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta não encontrada: " + accountId);
        }
        accountOpt.get().subtract(amount, TransactionType.WITHDRAWAL, "Saque de valor " + amount);
    }

    public void transferByPix(String sourceAccountId, String pixKey, BigDecimal amount) throws AccountNotFoundException, InsufficientFundsException {
        Optional<CheckingAccount> sourceAccountOpt = accountRepository.findById(sourceAccountId);
        if (sourceAccountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta de origem não encontrada: " + sourceAccountId);
        }

        Optional<CheckingAccount> destinationAccountOpt = accountRepository.findByPixKey(pixKey);
        if (destinationAccountOpt.isEmpty()) {
            throw new AccountNotFoundException("Conta de destino (PIX) não encontrada para a chave: " + pixKey);
        }

        CheckingAccount sourceAccount = sourceAccountOpt.get();
        CheckingAccount destinationAccount = destinationAccountOpt.get();

        sourceAccount.subtract(amount, TransactionType.TRANSFER_BY_PIX, "Transferência PIX para " + destinationAccount.getClient().getName());
        destinationAccount.add(amount, TransactionType.TRANSFER_BY_PIX, "Recebimento PIX de " + sourceAccount.getClient().getName());
    }

    // Mtodo para obter o saldo
    public BigDecimal getCheckingAccountBalance(String accountId) throws AccountNotFoundException {
        return accountRepository.findById(accountId)
                .map(account -> account.getAmount().getMoney())
                .orElseThrow(() -> new AccountNotFoundException("Conta corrente não encontrada."));
    }
    // Metodo de exemplo para criar uma conta inicial
    public void createSampleAccount() {
        Client client1 = new Client("123.456.789-00", "João Silva");
        CheckingAccount account1 = new CheckingAccount(client1, "joao.silva@email.com");
        account1.add(new BigDecimal("1000.00"), TransactionType.DEPOSIT, "Depósito inicial");
        accountRepository.save(account1);

        System.out.println("Conta de exemplo criada com sucesso! ID: " + account1.getIdAccount());

        Client client2 = new Client("987.654.321-99", "Maria Oliveira");
        CheckingAccount account2 = new CheckingAccount(client2, "maria.oliveira@email.com");
        account2.add(new BigDecimal("500.00"), TransactionType.DEPOSIT, "Depósito inicial");
        accountRepository.save(account2);
    }
}

