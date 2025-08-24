package com.anamariafelix.msavaliadorcredito.infra.mqueue;

import com.anamariafelix.msavaliadorcredito.domain.model.DadosSolicitacaoEmicaoCartao;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class SolicitacaoEmicaoCartoesPublisheRabbitMq {

    private final RabbitTemplate rabbitTemplate;
    private final Queue queueEmissaoCartoes; //injeção do metodo que foi criado na classe de configuração MQconfig

    public void solicitarCartao(DadosSolicitacaoEmicaoCartao dados) throws JsonProcessingException {
        String json = convertJson(dados);
        rabbitTemplate.convertAndSend(queueEmissaoCartoes.getName(), json);//pega o nome da fila e os dados que foi recebido e transformado em json e vai fazer a publicação dentro do brouker
    }

    //converte as informações que ele recebeu em um json
    private String convertJson(DadosSolicitacaoEmicaoCartao dados) throws JsonProcessingException{
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(dados);
        return json;
    }
}
