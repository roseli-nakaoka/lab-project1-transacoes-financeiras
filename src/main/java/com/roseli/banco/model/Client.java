package com.roseli.banco.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class Client {
    private String cpf;
    private String name;

    public Client(String cpf, String name) {
        this.cpf = cpf;
        this.name = name;
    }
}