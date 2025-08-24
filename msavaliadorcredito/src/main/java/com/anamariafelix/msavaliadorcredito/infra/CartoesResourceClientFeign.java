package com.anamariafelix.msavaliadorcredito.infra;

import com.anamariafelix.msavaliadorcredito.domain.model.CartaoClienteDTO;
import com.anamariafelix.msavaliadorcredito.domain.model.CartaoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(value = "mscartoes", path = "cartoes")
public interface CartoesResourceClientFeign {

    @GetMapping(params = "cpf")
    ResponseEntity<List<CartaoClienteDTO>> getCartoesByCliente(@RequestParam("cpf") String cpf);

    @GetMapping(params = "renda")
    ResponseEntity<List<CartaoDTO>> getCartaoRendaAteh(@RequestParam("renda") Long renda);
}
