package com.anamariafelix.msclientes.application;

import com.anamariafelix.msclientes.application.representation.ClienteSveRequest;
import com.anamariafelix.msclientes.domain.Cliente;
import com.anamariafelix.msclientes.service.ClienteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@Slf4j
@RequestMapping("/clientes")
public class ClientesResource {

    private final ClienteService clienteService;

    @GetMapping
    public String status(){ //usado para saber se o microsserviço esta de pe
        log.info("Obtendo o status do microsservice de clientes");
        return "ok";
    }

    @PostMapping
    public ResponseEntity save(@RequestBody ClienteSveRequest request){
        Cliente cliente = request.toModel();
        clienteService.save(cliente);
        URI henderLocation = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .query("cpf={cpf}")
                .buildAndExpand(cliente.getCpf())
                .toUri();
        return ResponseEntity.created(henderLocation).build();
    }

    @GetMapping(params = "cpf")
    public ResponseEntity dadosCliente(@RequestParam("cpf") String cpf){
        Optional<Cliente> cliente = clienteService.getByCpf(cpf);

        if(cliente.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cliente);
    }
}
