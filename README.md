# lab-project1: Controle de Transações Financeiras com POO

Projeto do bootcamp NTT DATA - Java e IA / DIO : Controle de Transações Financeiras com POO

## Visão Geral do Projeto
O projeto é um sistema bancário em linha de comando, desenvolvido em **Java**, que simula operações financeiras básicas. Ele foi construído com foco em demonstrar e aplicar conceitos de **Programação Orientada a Objetos (POO)**, como herança, encapsulamento, polimorfismo e composição.

O sistema permite a criação de **contas correntes** e **contas de investimento**, além de operações como depósitos, saques, transferências e gestão de carteira de investimentos.

## Funcionalidades
O programa oferece um menu interativo com as seguintes funcionalidades:

### Gestão de Contas
- Cadastrar uma nova conta corrente.
- Listar todas as contas correntes existentes.
- Verificar o saldo de uma conta corrente.
- Ver o histórico de transações de uma conta.

### Operações Financeiras
- Realizar depósitos e saques.
- Fazer transferências via PIX.

### Gestão de Investimentos
- Cadastrar produtos de investimento (ex: CDB, LCI).
- Abrir contas de investimento vinculadas a uma conta corrente.
- Fazer novas aplicações em um investimento existente.
- Resgatar o valor total de um investimento.
- Listar produtos de investimento disponíveis.
- Listar as contas de investimento de um cliente.
- Verificar o saldo e o rendimento de um investimento individual.
- Verificar o saldo total da carteira de investimentos do cliente.
- Simular o rendimento diário de todos os investimentos.

### Flexibilidade
As taxas de rendimento dos investimentos são obtidas de forma dinâmica a partir do produto cadastrado, tornando o sistema **flexível e escalável**.

## Estrutura do Projeto
O projeto é organizado em pacotes, seguindo as melhores práticas de desenvolvimento em Java:
```plaintext
    ├── BankServiceApp.java
    ├── Main.java
    ├── enums
    │   ├── AccountType.java
    │   └── TransactionType.java
    ├── exception
    │   ├── AccountNotFoundException.java
    │   ├── InsufficientFundsException.java
    │   ├── InvalidInputException.java
    │   └── PixKeyAlreadyExistsException.java
    ├── model
    │   ├── Account.java
    │   ├── Amount.java
    │   ├── CheckingAccount.java
    │   ├── Client.java
    │   ├── Investment.java
    │   ├── InvestmentAccount.java
    │   └── Transaction.java
    ├── repository
    │   ├── AccountRepository.java
    │   └── InvestmentRepository.java
    ├── service
    │   ├── AccountService.java
    │   └── InvestmentService.java
    └── util
        └── Validator.java

```

- `/`: Pacote principal que contém a classe **Main** e o **BankServiceApp**.
- `/enum`: Contém enums, como **TransactionType** e **AccountType**
- `/common`: Contém classes utilitárias, como o **Validator**.
- `/exception`: Armazena as classes de exceção customizadas, como **InsufficientFundsException** e **AccountNotFoundException**.
- `/model`: Contém todas as classes que representam os objetos do sistema (**Account**, **Client**, **Transaction**, **Investment**, etc.).
- `/repository`: Simula um banco de dados em memória para armazenar os objetos das contas e investimentos.
- `/service`: Contém a lógica de negócio (**AccountService**, **InvestmentService**), que coordena as operações e interage com os repositórios.

## Como Executar o Programa
1. Clone este repositório para o seu ambiente local.
2. Abra o projeto em sua IDE (IntelliJ IDEA, Eclipse, VS Code, etc.).
3. Verifique se todas as bibliotecas necessárias, como o **Lombok**, estão configuradas corretamente.
4. Execute a classe `/Main`.
5. O programa irá iniciar no terminal, exibindo um menu interativo para que você possa começar a usar o sistema.

