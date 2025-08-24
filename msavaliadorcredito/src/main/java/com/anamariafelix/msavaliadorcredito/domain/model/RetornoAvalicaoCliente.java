package com.anamariafelix.msavaliadorcredito.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class RetornoAvalicaoCliente {

    private List<CartaoAprovado> cartaoAprovado;
}
