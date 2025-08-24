package com.anamariafelix.mscloudgatway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.Bean;

@EnableEurekaClient
@EnableDiscoveryClient
@SpringBootApplication
public class MscloudgatwayApplication {
	//sempre subir por ultimo, pq ele vai buscar os serviçoes do eureka e registrar aqui, coso o serviço ainda n esteja lá ele vaigeristrar so os que estao, se o serviço for pra la depois ele n vai esta no gatewy, por isso importante subir ele por ultimo
	public static void main(String[] args) {
		SpringApplication.run(MscloudgatwayApplication.class, args);
	}

	//toda vez q criar um microsserviço q for registrado pelo eureka pode vim aki e colocar ele para fazer o banlanceamento de cargas tbm
	//faz o balanceamento de carga
	//faz o roteamento das rotas para o discovery serve(eureka)
	@Bean  //roteador
	public RouteLocator routes(RouteLocatorBuilder builder){
		return builder
				.routes()
					.route(r -> r.path("/clientes/**").uri("lb://msclientes"))//toda vez q receber uma requisição para o caminho de clientes ele cai nogatware e é feito o balanceameto de cargas
					.route(r -> r.path("/cartoes/**").uri("lb://mscartoes"))
					.route(r -> r.path("/avaliacoes-credito/**").uri("lb://msavaliadorcredito"))
				.build();
	}
}
