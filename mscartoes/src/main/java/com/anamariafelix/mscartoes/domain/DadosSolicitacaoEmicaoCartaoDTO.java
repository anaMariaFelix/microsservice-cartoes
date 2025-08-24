package com.anamariafelix.mscartoes.domain;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DadosSolicitacaoEmicaoCartaoDTO { //recebe os dados que estao sendo enviados do misserviço de avaliadorCredito

    private Long idCartao;
    private String cpf;
    private String endereco;
    private BigDecimal limiteLiberado;
}
