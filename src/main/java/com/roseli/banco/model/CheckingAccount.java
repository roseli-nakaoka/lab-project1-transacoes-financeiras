package com.roseli.banco.model;

import com.roseli.banco.enums.AccountType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckingAccount extends Account {
    private Client client;
    private String pixKey;

    public CheckingAccount(Client client, String pixKey) {
        super(AccountType.CHECKING);
        this.idAccount = "CHK-" + super.getIdAccount();
        this.client = client;
        this.pixKey = pixKey;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Detalhes da Conta Corrente ---").append("\n");
        sb.append("ID da Conta: ").append(this.idAccount).append("\n");
        sb.append("Cliente: ").append(client.getName()).append("\n");
        sb.append("CPF: ").append(client.getCpf()).append("\n");
        sb.append("Chave PIX: ").append(pixKey).append("\n");
        sb.append("Saldo: R$").append(amount.getMoney()).append("\n");
        sb.append("--- Histórico de Transações ---").append("\n");
        amount.getHistoryTransaction().forEach(t -> sb.append(t.toString()).append("\n"));
        sb.append("---------------------------------").append("\n");
        return sb.toString();
    }
}

