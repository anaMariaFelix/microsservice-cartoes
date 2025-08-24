package com.anamariafelix.msclientes.application.representation;

import com.anamariafelix.msclientes.domain.Cliente;
import lombok.Data;

@Data
public class ClienteSveRequest {

    private String cpf;
    private String nome;
    private String idade;

    public Cliente toModel(){
        return new Cliente(cpf,nome,idade);
    }
}
