package com.anamariafelix.msavaliadorcredito.infra;

import com.anamariafelix.msavaliadorcredito.domain.model.DadosClienteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

//nome do microsserviçoes tem que esta igual o q esta no application.yml do mscliente
@FeignClient(value = "msclientes",path = "/clientes")//path igual o do controller do mscliente
public interface ClienteResourceClientFeign {

    //os metodos da interface tem ser baseados ao que esta implementado no microsserviço q ele vai fazer a comunicação, ou seja a assinatura dos endpoints
    @GetMapping
    String status();

    @GetMapping(params = "cpf") //passa o tipo do dado que é recebido no responseEntity
    ResponseEntity<DadosClienteDTO> dadosCliente(@RequestParam("cpf") String cpf);

}
