package com.anamariafelix.mscartoes.application.representation;

import com.anamariafelix.mscartoes.domain.BandeiraCartao;
import com.anamariafelix.mscartoes.domain.CartaoCliente;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartoesPorClienteResponse {

    private String nome;
    private String bandeira;
    private BigDecimal limiteLiberado;

    public static CartoesPorClienteResponse fromModel(CartaoCliente cartaoCliente){
        return  new CartoesPorClienteResponse(
                cartaoCliente.getCartao().getNome(),
                cartaoCliente.getCartao().getBandeira().toString(),
                cartaoCliente.getLimite()
        );
    }
}
