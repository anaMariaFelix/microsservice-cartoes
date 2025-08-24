package com.anamariafelix.mscartoes.application;

import com.anamariafelix.mscartoes.domain.CartaoCliente;
import com.anamariafelix.mscartoes.infra.repository.CartaoClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CartaoClienteService {

    private final CartaoClienteRepository cartaoClienteRepository;

    public List<CartaoCliente> listCartoesByCpf(String cpf){
        return cartaoClienteRepository.findByCpf(cpf);
    }
}
