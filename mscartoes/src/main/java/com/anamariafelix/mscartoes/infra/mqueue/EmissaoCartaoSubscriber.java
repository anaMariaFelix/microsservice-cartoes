package com.anamariafelix.mscartoes.infra.mqueue;

import com.anamariafelix.mscartoes.domain.Cartao;
import com.anamariafelix.mscartoes.domain.CartaoCliente;
import com.anamariafelix.mscartoes.domain.DadosSolicitacaoEmicaoCartaoDTO;
import com.anamariafelix.mscartoes.infra.repository.CartaoClienteRepository;
import com.anamariafelix.mscartoes.infra.repository.CartaoRespository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class EmissaoCartaoSubscriber {

    private final CartaoRespository cartaoRespository;
    private final CartaoClienteRepository cartaoClienteRepository;

    @RabbitListener(queues = "${mq.queues.emissao-cartoes}")//vai ficar escultando essa fila
    public void receberSolicitacaoEmissao(@Payload String payload){
        var mapper = new ObjectMapper(); //vai ser usado para fazer a descerialização do obj, recebido como json, vai passar a ser um obj DadosSolicitacaoEmicaoCartaoDTO
        try {
            DadosSolicitacaoEmicaoCartaoDTO dados = mapper.readValue(payload, DadosSolicitacaoEmicaoCartaoDTO.class);//descerialização

            Cartao cartao = cartaoRespository.findById(dados.getIdCartao()).orElseThrow();//vai buscar o cartao caso n ache lança uma exceção
            CartaoCliente cartaoCliente = new CartaoCliente();
            cartaoCliente.setCartao(cartao);
            cartaoCliente.setCpf(dados.getCpf());
            cartaoCliente.setLimite(dados.getLimiteLiberado());

            cartaoClienteRepository.save(cartaoCliente);

        } catch (Exception e) {
            log.error("Error ao receber solicitação de emissão de cartao: {}", e.getMessage());
        }
    }
}
