package com.anamariafelix.mscartoes.application;

import com.anamariafelix.mscartoes.domain.Cartao;
import com.anamariafelix.mscartoes.infra.repository.CartaoRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartaoService {

    private final CartaoRespository cartaoRespository;

    @Transactional
    public Cartao save(Cartao cartao){
        return cartaoRespository.save(cartao);
    }

    public List<Cartao> getCartaoRendaMenorIgual(Long renda){
        BigDecimal rendaBigDecimal = BigDecimal.valueOf(renda);
        return cartaoRespository.findByRendaLessThanEqual(rendaBigDecimal);
    }

}
