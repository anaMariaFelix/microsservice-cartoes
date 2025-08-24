package com.anamariafelix.msavaliadorcredito.application.exception;

import lombok.Getter;

public class ErroComunicacaoMicrosservicoException extends Exception{

    @Getter
    private Integer status;

    public ErroComunicacaoMicrosservicoException(String msg, Integer status){
        super(msg);
        this.status = status;
    }
}
