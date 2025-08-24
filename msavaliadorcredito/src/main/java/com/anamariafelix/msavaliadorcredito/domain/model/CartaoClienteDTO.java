package com.anamariafelix.msavaliadorcredito.domain.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartaoClienteDTO {

    private String nome;
    private String bandeira;
    private BigDecimal limiteLiberado;
}
