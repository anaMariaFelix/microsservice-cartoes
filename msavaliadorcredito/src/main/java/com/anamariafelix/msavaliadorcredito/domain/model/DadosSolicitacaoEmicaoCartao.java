package com.anamariafelix.msavaliadorcredito.domain.model;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class DadosSolicitacaoEmicaoCartao { //representa os dados com as infornações que são mandas pela fila, e depois vao ser transformados em json

    private Long idCartao;
    private String cpf;
    private String endereco;
    private BigDecimal limiteLiberado;
}
