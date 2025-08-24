package com.anamariafelix.msavaliadorcredito.config;

import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MQConfig {

    @Value("${mq.queues.emissao-cartoes}")//igual esta no application.yml
    private String emissaoCartaoFila;

    @Bean //queue para onde vai mandar publicar as msgs
    public Queue queueEmissaoCartoes(){
        return new Queue(emissaoCartaoFila, true);
    }
}
