package com.anamariafelix.mscartoes;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient  //eureka
@EnableRabbit        //rabbitmq precisa na anotação e da configuração application.yml tanto quem envia a msm como quem recebe tbm
public class MscartoesApplicationRabbitMq {

	public static void main(String[] args) {
		SpringApplication.run(MscartoesApplicationRabbitMq.class, args);
	}

}
