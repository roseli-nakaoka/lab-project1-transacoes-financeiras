package com.roseli.banco;

import com.roseli.banco.repository.AccountRepository;
import com.roseli.banco.repository.InvestmentRepository;
import com.roseli.banco.service.AccountService;
import com.roseli.banco.service.InvestmentService;

public class Main {

    public static void main(String[] args) {

        // Inicializa os repositórios que atuam como nosso "banco de dados" em memória
        AccountRepository accountRepository = new AccountRepository();
        InvestmentRepository investmentRepository = new InvestmentRepository();


        // Inicializa os serviços, injetando os repositórios que eles precisam para funcionar
        AccountService accountService = new AccountService(accountRepository);
        InvestmentService investmentService = new InvestmentService(investmentRepository, accountRepository);

        // Inicia a aplicação principal, que lida com o menu e a interação do usuário
        // injetando os serviços e repositórios
        BankServiceApp bankServiceApp = new BankServiceApp(accountService, investmentService, accountRepository, investmentRepository);
        bankServiceApp.start();
    }

}
