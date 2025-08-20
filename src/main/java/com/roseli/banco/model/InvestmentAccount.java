package com.roseli.banco.model;

import com.roseli.banco.enums.AccountType;
import com.roseli.banco.enums.TransactionType;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString

public class InvestmentAccount extends Account {
    private Investment investment;
    private CheckingAccount checkingAccount;
    private LocalDateTime creationDate;

    // Novo atributo para armazenar o rendimento acumulado
    protected BigDecimal rendimentos = BigDecimal.ZERO;

    public InvestmentAccount(Investment investment, CheckingAccount checkingAccount) {
        super(AccountType.INVESTIMENT);
        this.idAccount = "INV-" + super.getIdAccount();
        this.investment = investment;
        this.checkingAccount = checkingAccount;
        this.creationDate = LocalDateTime.now();
    }

    public void updateInvestment() {
        // Acessa a taxa anual do produto
        BigDecimal annualRate = this.investment.getTaxRate();

        // Converte a taxa anual para diária (divisão por 365)
        BigDecimal dailyRate = annualRate.divide(BigDecimal.valueOf(365), 10, BigDecimal.ROUND_HALF_UP);

        // Calcula o rendimento do dia
        BigDecimal dailyIncome = this.amount.getMoney().multiply(dailyRate);

        // Adiciona o rendimento ao saldo total
        add(dailyIncome, TransactionType.INVEST_APPLICATION, "Rendimento diário");

        // Acumula o rendimento
        this.rendimentos = this.rendimentos.add(dailyIncome);
    }

    // O cálculo de rendimento agora retorna apenas o valor acumulado no novo atributo
    public BigDecimal calculateIncome() {
        return this.rendimentos;
    }

    // Zera rendimentos
    public void resetRendimentos() {
        this.rendimentos = BigDecimal.ZERO;
    }

    // Novo metodo para obter o saldo principal (sem o rendimento)
    public BigDecimal getPrincipal() {
        return this.amount.getMoney().subtract(this.rendimentos);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Detalhes da Aplicação de Investimento ---").append("\n");
        sb.append("ID da Aplicação de Investimento: ").append(getIdAccount()).append("\n");
        sb.append("ID da Conta Corrente: ").append(getCheckingAccount().getIdAccount()).append("\n");
        sb.append("Data da Aplicação Incial: ").append(getCreationDate()).append("\n");
        sb.append("Detalhes do Investimento: ").append(this.getInvestment()).append("\n");
        sb.append("--------------------------------------------").append("\n");
        return sb.toString();
    }

}