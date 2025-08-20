package com.roseli.banco;

import com.roseli.banco.exception.AccountNotFoundException;
import com.roseli.banco.exception.PixKeyAlreadyExistsException;
import com.roseli.banco.model.CheckingAccount;
import com.roseli.banco.model.Client;
import com.roseli.banco.model.Investment;
import com.roseli.banco.model.InvestmentAccount;
import com.roseli.banco.repository.AccountRepository;
import com.roseli.banco.repository.InvestmentRepository;
import com.roseli.banco.service.AccountService;
import com.roseli.banco.service.InvestmentService;
import com.roseli.banco.util.Validator;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class BankServiceApp {

    private final AccountService accountService;
    private final InvestmentService investmentService;
    private final AccountRepository accountRepository;
    private final InvestmentRepository investmentRepository;
    private final Scanner scanner = new Scanner(System.in);

    public BankServiceApp(AccountService accountService, InvestmentService investmentService, AccountRepository accountRepository, InvestmentRepository investmentRepository) {
        this.accountService = accountService;
        this.investmentService = investmentService;
        this.accountRepository = accountRepository;
        this.investmentRepository = investmentRepository;
    }

    public void start() {
        System.out.println("Bem-vindo ao sistema bancário!");

        while (true) {
            showMenu();
            String option = scanner.nextLine();

            try {
                switch (option) {
                    case "1":
                        createAccount();
                        break;
                    case "2":
                        createInvestmentProduct();
                        break;
                    case "3":
                        openInvestmentAccount();
                        break;
                    case "4":
                        deposit();
                        break;
                    case "5":
                        withdraw();
                        break;
                    case "6":
                        transferByPix();
                        break;
                    case "7":
                        applyToExistingInvestment();
                        break;
                    case "8":
                        redeemInvestment();
                        break;
                    case "9":
                        listCheckingAccounts();
                        break;
                    case "10":
                        listInvestmentProducts();
                        break;
                    case "11":
                        listInvestmentAccounts();
                        break;
                    case "12":
                        updateInvestments();
                        break;
                    case "13":
                        checkCheckingAccountBalance();
                        break;
                    case "14":
                        checkInvestmentBalance();
                        break;
                    case "15":
                        checkTotalInvestmentPortfolio();
                        break;
                    case "16":
                        showAccountHistory();
                        break;
                    case "17":
                        addPixKey();
                        break;
                    case "18":
                        System.out.println("Saindo do sistema. Obrigado!");
                        return;
                    default:
                        System.out.println("Opção inválida. Por favor, tente novamente.");

                }
            } catch (Exception e) {
                System.err.println("Erro: " + e.getMessage());
            }
        }
    }

    private void showMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Cadastrar uma Conta");
        System.out.println("2. Cadastrar um Investimento (Produto)");
        System.out.println("3. Abertura de um Investimento do cliente");
        System.out.println("4. Depósito");
        System.out.println("5. Saque");
        System.out.println("6. Transferência via PIX");
        System.out.println("7. Investir (adicionar valor a investimento existente)");
        System.out.println("8. Resgatar Investimento (total)");
        System.out.println("9. Listar Contas Correntes");
        System.out.println("10. Listar Investimentos (Produtos)");
        System.out.println("11. Listar Carteira de Investimentos do Cliente");
        System.out.println("12. Atualizar Investimentos (rendimento)");
        System.out.println("13. Saldo da Conta Corrente");
        System.out.println("14. Saldo e Rendimento de um Investimento");
        System.out.println("15. Saldo Total da Carteira de Investimentos");
        System.out.println("16. Histórico de Conta");
        System.out.println("17. Cadastrar chave PIX");
        System.out.println("18. Sair");
        System.out.print("Escolha uma opção: ");
    }

    // Métodos para cada opção do menu (criados ou modificados)

    private void createAccount() {
        System.out.print("CPF do cliente (000.000.000-00): ");
        String cpf = scanner.nextLine();
        System.out.print("Nome do cliente: ");
        String name = scanner.nextLine();
        System.out.print("Chave PIX inicial (opcional): ");
        String pixKey = scanner.nextLine();
        System.out.print("Valor do depósito inicial: ");
        String initialDepositStr = scanner.nextLine();

        try {
            Validator.validateCpf(cpf);
            Validator.validateAmount(initialDepositStr);
            BigDecimal initialDeposit = new BigDecimal(initialDepositStr);

            Client client = new Client(cpf, name);
            accountService.createAccount(client, pixKey, initialDeposit);
            System.out.println("Conta criada com sucesso.");
        } catch (Exception e) {
            System.err.println("Erro ao criar conta: " + e.getMessage());
        }
    }

    private void createInvestmentProduct() {
        System.out.print("Descrição do investimento: ");
        String description = scanner.nextLine();
        System.out.print("Taxa de retorno anual (Ex: 0.05 para 5%): ");
        String taxRateStr = scanner.nextLine();
        System.out.print("Fundo inicial padrão: ");
        String initialFundStr = scanner.nextLine();

        try {
            BigDecimal taxRate = new BigDecimal(taxRateStr);
            BigDecimal initialFund = new BigDecimal(initialFundStr);
            Investment investment = investmentService.createInvestmentProduct(description, taxRate, initialFund);
            System.out.println("Produto de investimento '" + investment.getDescription() + "' criado com sucesso com ID: " + investment.getId());
        } catch (Exception e) {
            System.err.println("Erro ao criar investimento: " + e.getMessage());
        }
    }

    private void openInvestmentAccount() {
        System.out.print("ID da conta corrente: ");
        String accountId = scanner.nextLine();
        System.out.print("ID do produto de investimento a ser aplicado: ");
        long investmentProductId = Long.parseLong(scanner.nextLine());

        try {
            investmentService.openInvestmentAccount(accountId, investmentProductId);
            System.out.println("Investimento aberto com sucesso.");
        } catch (Exception e) {
            System.err.println("Erro ao abrir investimento: " + e.getMessage());
        }
    }

    private void deposit() {
        System.out.print("ID da conta: ");
        String accountId = scanner.nextLine();
        System.out.print("Valor do depósito: ");
        String amountStr = scanner.nextLine();

        try {
            BigDecimal amount = new BigDecimal(amountStr);
            accountService.deposit(accountId, amount);
            System.out.println("Depósito realizado com sucesso.");
        } catch (Exception e) {
            System.err.println("Erro ao realizar depósito: " + e.getMessage());
        }
    }

    private void withdraw() {
        System.out.print("ID da conta: ");
        String accountId = scanner.nextLine();
        System.out.print("Valor do saque: ");
        String amountStr = scanner.nextLine();

        try {
            BigDecimal amount = new BigDecimal(amountStr);
            accountService.withdrawal(accountId, amount);
            System.out.println("Saque realizado com sucesso.");
        } catch (Exception e) {
            System.err.println("Erro ao realizar saque: " + e.getMessage());
        }
    }

    private void transferByPix() {
        System.out.print("ID da conta de origem: ");
        String sourceAccountId = scanner.nextLine();
        System.out.print("Chave PIX do destinatário: ");
        String pixKey = scanner.nextLine();
        System.out.print("Valor da transferência: ");
        String amountStr = scanner.nextLine();

        try {
            BigDecimal amount = new BigDecimal(amountStr);
            accountService.transferByPix(sourceAccountId, pixKey, amount);
            System.out.println("Transferência realizada com sucesso.");
        } catch (Exception e) {
            System.err.println("Erro ao realizar transferência: " + e.getMessage());
        }
    }

    private void applyToExistingInvestment() {
        System.out.print("ID da conta corrente: ");
        String accountId = scanner.nextLine();
        System.out.print("ID da conta de investimento: ");
        String investmentAccountId = scanner.nextLine();
        System.out.print("Valor a ser investido: ");
        String amountStr = scanner.nextLine();

        try {
            BigDecimal amount = new BigDecimal(amountStr);
            investmentService.applyToExistingInvestment(accountId, investmentAccountId, amount);
            System.out.println("Valor adicionado ao investimento com sucesso.");
        } catch (Exception e) {
            System.err.println("Erro ao investir: " + e.getMessage());
        }
    }

    private void redeemInvestment() {
        System.out.print("ID da conta de investimento: ");
        String investmentAccountId = scanner.nextLine();

        try {
            investmentService.redeemTotalInvestment(investmentAccountId);
            System.out.println("Resgate total do investimento realizado com sucesso.");
        } catch (Exception e) {
            System.err.println("Erro ao resgatar investimento: " + e.getMessage());
        }
    }

    private void listCheckingAccounts() {
        System.out.println("\n--- Contas Correntes Cadastradas ---");
        List<CheckingAccount> accounts = accountRepository.findAll();
        if (accounts.isEmpty()) {
            System.out.println("Nenhuma conta corrente cadastrada.");
        } else {
            accounts.forEach(System.out::println);
        }
    }

    private void listInvestmentProducts() {
        System.out.println("\n--- Produtos de Investimento ---");
        List<Investment> investments = investmentRepository.findAllInvestments();
        if (investments.isEmpty()) {
            System.out.println("Nenhum produto de investimento cadastrado.");
        } else {
            investments.forEach(System.out::println);
        }
    }

    private void listInvestmentAccounts() {
        System.out.print("ID da conta corrente do cliente: ");
        String accountId = scanner.nextLine();
        System.out.println("\n--- Carteira de Investimentos do Cliente ---");
        List<InvestmentAccount> investmentAccounts = investmentRepository.findByCheckingAccountId(accountId);
        if (investmentAccounts.isEmpty()) {
            System.out.println("Nenhum investimento encontrado para esta conta.");
        } else {
            investmentAccounts.forEach(System.out::println);
        }
    }

    private void updateInvestments() {
        System.out.println("Atualizando rendimentos de todos os investimentos...");
        investmentService.updateAllInvestments();
        System.out.println("Atualização de rendimentos concluída.");
    }

    private void showAccountHistory() {
        System.out.print("ID da conta (corrente ou investimento): ");
        String accountId = scanner.nextLine();
        try {
            Optional<CheckingAccount> checkingAccountOpt = accountRepository.findById(accountId);
            if (checkingAccountOpt.isPresent()) {
                System.out.println("\n--- Histórico da Conta Corrente ---");
                checkingAccountOpt.get().getHistory().forEach(System.out::println);
            } else {
                Optional<InvestmentAccount> investmentAccountOpt = investmentRepository.findById(accountId);
                if (investmentAccountOpt.isPresent()) {
                    System.out.println("\n--- Histórico da Conta de Investimento ---");
                    investmentAccountOpt.get().getHistory().forEach(System.out::println);
                } else {
                    System.out.println("Conta não encontrada.");
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao buscar histórico: " + e.getMessage());
        }
    }

    public void addPixKey() throws AccountNotFoundException, PixKeyAlreadyExistsException {

        System.out.print("ID da conta corrente do cliente: ");
        String accountId = scanner.nextLine();

        System.out.print("Chave PIX inicial (opcional): ");
        String pixKey = scanner.nextLine();

        accountService.addPixKey(accountId, pixKey);
        System.out.println("Chave Pix adicionada com sucesso.");
    }

    // Metodo para Saldo da Conta Corrente
    private void checkCheckingAccountBalance() {
        System.out.print("ID da conta corrente: ");
        String accountId = scanner.nextLine();
        try {
            BigDecimal balance = accountService.getCheckingAccountBalance(accountId);
            System.out.printf("Saldo da conta corrente %s: R$ %.2f\n", accountId, balance);
        } catch (AccountNotFoundException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    // Metodo para Saldo e Rendimento de um Investimento
    private void checkInvestmentBalance() {
        System.out.print("ID da conta de investimento: ");
        String investmentAccountId = scanner.nextLine();
        try {
            Optional<InvestmentAccount> investmentAccountOpt = investmentRepository.findById(investmentAccountId);
            if (investmentAccountOpt.isPresent()) {
                InvestmentAccount account = investmentAccountOpt.get();
                BigDecimal totalBalance = account.getAmount().getMoney();
                BigDecimal income = account.calculateIncome();
                BigDecimal principal = account.getPrincipal();

                System.out.printf("--- Detalhes do Investimento %s ---\n", investmentAccountId);
                System.out.printf("Saldo Total (Principal + Rendimentos): R$ %.2f\n", totalBalance);
                System.out.printf("Valor Principal: R$ %.2f\n", principal);
                System.out.printf("Rendimento Acumulado: R$ %.2f\n", income);
            } else {
                System.out.println("Conta de investimento não encontrada.");
            }
        } catch (Exception e) {
            System.err.println("Erro ao consultar saldo: " + e.getMessage());
        }
    }

    // Metodo para Saldo Total da Carteira de Investimentos
    private void checkTotalInvestmentPortfolio() {
        System.out.print("ID da conta corrente do cliente: ");
        String checkingAccountId = scanner.nextLine();
        try {
            BigDecimal totalBalance = investmentService.getTotalInvestmentBalance(checkingAccountId);
            BigDecimal totalIncome = investmentService.getTotalInvestmentIncome(checkingAccountId);

            System.out.printf("--- Carteira de Investimentos do Cliente %s ---\n", checkingAccountId);
            System.out.printf("Saldo Total da Carteira: R$ %.2f\n", totalBalance);
            System.out.printf("Rendimento Total da Carteira: R$ %.2f\n", totalIncome);
        } catch (AccountNotFoundException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

}
