package com.anamariafelix.msavaliadorcredito.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder //facilitar a crição de um objeto do tipo cliente
public class SituacaoCliente {

    private DadosClienteDTO cliente;
    private List<CartaoClienteDTO> cartao;
}
