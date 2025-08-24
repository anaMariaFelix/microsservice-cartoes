package com.anamariafelix.msavaliadorcredito.application;

import com.anamariafelix.msavaliadorcredito.application.exception.DadosClienteNotFoundException;
import com.anamariafelix.msavaliadorcredito.application.exception.ErroComunicacaoMicrosservicoException;
import com.anamariafelix.msavaliadorcredito.application.exception.ErrorSolicitacaoCartaoException;
import com.anamariafelix.msavaliadorcredito.domain.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/avaliacoes-credito")
public class AvaliadorCreditoController {

    private final AvaliadorCreditoService avaliadorCreditoService;

    @GetMapping
    public String status(){
        return "ok";
    }

    @GetMapping(value = "situacao-cliente",params = "cpf")
    public ResponseEntity consultaSituacaoCliente(@RequestParam("cpf") String cpf){

        try {
            SituacaoCliente situacaoCliente = avaliadorCreditoService.obterSituacaoCliente(cpf);
            return ResponseEntity.ok(situacaoCliente);
        } catch (DadosClienteNotFoundException e) {
            return ResponseEntity.notFound().build(); //caso n consiga encontra o cliente pelo cpf que foi informado

        } catch (ErroComunicacaoMicrosservicoException e) {
            return ResponseEntity.status(HttpStatus.resolve(e.getStatus())).body(e.getMessage());//caso de erro na comunicação com feign
        }
    }

    @PostMapping
    public ResponseEntity realizarAvaliacao(@RequestBody DadosAvaliacao dados){
        try {
            RetornoAvalicaoCliente retornoAvalicaoCliente = avaliadorCreditoService.realizarAvaliacao(dados.getCpf(), dados.getRenda());
            return ResponseEntity.ok(retornoAvalicaoCliente);

        } catch (DadosClienteNotFoundException e) {
            return ResponseEntity.notFound().build(); //caso n consiga encontra o cliente pelo cpf que foi informado

        } catch (ErroComunicacaoMicrosservicoException e) {
            return ResponseEntity.status(HttpStatus.resolve(e.getStatus())).body(e.getMessage());//caso de erro na comunicação com feign
        }
    }

    @PostMapping("solicitacoes-cartao")
    public ResponseEntity solicitarCartao(@RequestBody DadosSolicitacaoEmicaoCartao dados){
        try {
            ProtocoloSolicitacaoCartao protocoloSolicitacaoCartao = avaliadorCreditoService.solicitacaoEmissaoCartao(dados);
            return ResponseEntity.ok(protocoloSolicitacaoCartao);

        } catch (ErrorSolicitacaoCartaoException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());//caso esse erro seja capturado sera retornado esse responseEntity que fala que n é erro do cliente, mas sim um error interno

        }
    }
}
