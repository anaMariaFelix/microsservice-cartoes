package com.anamariafelix.msavaliadorcredito.application;

import com.anamariafelix.msavaliadorcredito.application.exception.DadosClienteNotFoundException;
import com.anamariafelix.msavaliadorcredito.application.exception.ErroComunicacaoMicrosservicoException;
import com.anamariafelix.msavaliadorcredito.application.exception.ErrorSolicitacaoCartaoException;
import com.anamariafelix.msavaliadorcredito.domain.model.*;
import com.anamariafelix.msavaliadorcredito.infra.CartoesResourceClientFeign;
import com.anamariafelix.msavaliadorcredito.infra.ClienteResourceClientFeign;
import com.anamariafelix.msavaliadorcredito.infra.mqueue.SolicitacaoEmicaoCartoesPublisheRabbitMq;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class AvaliadorCreditoService {

    //injeção das interfaces o Feign
    private final ClienteResourceClientFeign clienteResourceClient; //injeção de dependencia da interface do openfeing que faz a comunicação com o microsserviço de mscliente
    private final CartoesResourceClientFeign cartoesResourceClientFeign;
    private final SolicitacaoEmicaoCartoesPublisheRabbitMq solicitacaoEmicaoCartoesPublisheRabbitMq;

    //faz a comunicação com os microsserviços de cartao e cliente usando o feign
    public SituacaoCliente obterSituacaoCliente(String cpf) throws DadosClienteNotFoundException, ErroComunicacaoMicrosservicoException {
        try{
            ResponseEntity<DadosClienteDTO> dadosClienteDTOResponse = clienteResourceClient.dadosCliente(cpf);
            ResponseEntity<List<CartaoClienteDTO>> cartoesByCliente = cartoesResourceClientFeign.getCartoesByCliente(cpf);

            return SituacaoCliente
                    .builder()
                    .cliente(dadosClienteDTOResponse.getBody())
                    .cartao(cartoesByCliente.getBody())
                    .build();
        }catch (FeignException.FeignClientException e){
            int status = e.status();
            if(HttpStatus.NOT_FOUND.value() == status){
                throw new DadosClienteNotFoundException();
            }
            throw new ErroComunicacaoMicrosservicoException(e.getMessage(), status);
        }
    }

    public RetornoAvalicaoCliente realizarAvaliacao(String cpf, Long renda) throws DadosClienteNotFoundException, ErroComunicacaoMicrosservicoException{
         try {
             ResponseEntity<DadosClienteDTO> dadosClienteDTOResponse = clienteResourceClient.dadosCliente(cpf);
             ResponseEntity<List<CartaoDTO>> cartaoRendaAteh = cartoesResourceClientFeign.getCartaoRendaAteh(renda);

             List<CartaoDTO> cartoes = cartaoRendaAteh.getBody(); //lista de cartoes que o cliente pode ter

             //calculo é a idade dele dividido por 10 e multiplicado pelo limite basico.
             var listaCartoesAprovados = cartoes.stream().map(c -> {

                 DadosClienteDTO dadosClienteDTO = dadosClienteDTOResponse.getBody();

                 BigDecimal limiteBasico = c.getLimiteBasico();
                 BigDecimal idadeBD = BigDecimal.valueOf(dadosClienteDTO.getIdade());
                 var fator = idadeBD.divide(BigDecimal.valueOf(10));
                 BigDecimal limiteAprovado = fator.multiply(limiteBasico);

                 CartaoAprovado aprovado = new CartaoAprovado();
                 aprovado.setCartao(c.getNome());
                 aprovado.setBandeira(c.getBandeira());
                 aprovado.setLimiteAprovado(limiteAprovado);
                 return aprovado;

             }).collect(Collectors.toList());

             return new RetornoAvalicaoCliente(listaCartoesAprovados);

         }catch (FeignException.FeignClientException e){
             int status = e.status();
             if(HttpStatus.NOT_FOUND.value() == status){
                 throw new DadosClienteNotFoundException();
             }
             throw new ErroComunicacaoMicrosservicoException(e.getMessage(), status);
         }
    }

    //retorna o protocolo para a api
    public ProtocoloSolicitacaoCartao solicitacaoEmissaoCartao(DadosSolicitacaoEmicaoCartao dados){
        try{
            solicitacaoEmicaoCartoesPublisheRabbitMq.solicitarCartao(dados);
            String protocolo = UUID.randomUUID().toString(); //gera um rach/codigo aleatorio para cimular um numro de protocolo quando é solicitado uma emissao de cartao
            return new ProtocoloSolicitacaoCartao(protocolo);

        }catch (Exception e){//catch para caso de erro na hora de transformar os dados em json ou caso o rabbitmq esteja fora do ar
            throw new ErrorSolicitacaoCartaoException(e.getMessage());
        }
    }

}
