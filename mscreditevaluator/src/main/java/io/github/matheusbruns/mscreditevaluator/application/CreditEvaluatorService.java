package io.github.matheusbruns.mscreditevaluator.application;

import com.fasterxml.jackson.core.JsonProcessingException;
import feign.FeignException;
import io.github.matheusbruns.mscreditevaluator.application.exception.CustomerDataNotFoundException;
import io.github.matheusbruns.mscreditevaluator.application.exception.ErroSolicitacaoCartaoException;
import io.github.matheusbruns.mscreditevaluator.application.exception.FeignMicroservicesException;
import io.github.matheusbruns.mscreditevaluator.domain.model.*;
import io.github.matheusbruns.mscreditevaluator.infra.clients.CardsResourceClient;
import io.github.matheusbruns.mscreditevaluator.infra.clients.CustomerResourceClient;
import io.github.matheusbruns.mscreditevaluator.infra.mqueue.SolicitacaoEmissaoCartaoPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CreditEvaluatorService {

    private final CustomerResourceClient customerResourceClient;
    private final CardsResourceClient cardsResourceClient;
    private final SolicitacaoEmissaoCartaoPublisher solicitacaoEmissaoCartaoPublisher;


    public CustomerSituation getCustomerSituation(String cpf)
            throws CustomerDataNotFoundException, FeignMicroservicesException {

        try {
            ResponseEntity<CustomerData> customerDataResponse = customerResourceClient.getCustomerData(cpf);
            ResponseEntity<List<CustomerCard>> customerCardDataResponse = cardsResourceClient.getCardsByCustomer(cpf);

            return CustomerSituation.builder()
                    .customer(customerDataResponse.getBody())
                    .customerCards(customerCardDataResponse.getBody())
                    .build();
        } catch (FeignException.FeignClientException e) {
            int status = e.status();
            if (HttpStatus.NOT_FOUND.value() == status) {
                throw new CustomerDataNotFoundException();
            }
            throw new FeignMicroservicesException(e.getMessage(), status);
        }
    }

    public CustomerEvaluation doEvaluation(String cpf, Long income)
            throws CustomerDataNotFoundException, FeignMicroservicesException {

        try {
            ResponseEntity<CustomerData> customerDataResponse = customerResourceClient.getCustomerData(cpf);
            ResponseEntity<List<Card>> cardsResponse = cardsResourceClient.getCardsIncomeUntil(income);

            List<Card> cards = cardsResponse.getBody();
            var approvedCards = cards.stream().map(card -> {
                CustomerData customerData = customerDataResponse.getBody();

                BigDecimal basicLimit = card.getBasicLimit();
                BigDecimal incomeBD = BigDecimal.valueOf(income);
                BigDecimal ageBD = BigDecimal.valueOf(customerData.getAge());
                var factor = ageBD.divide(BigDecimal.valueOf(10));
                BigDecimal approvedLimit = factor.multiply(basicLimit);

                ApprovedCard approved = new ApprovedCard();
                approved.setCard(card.getName());
                approved.setBrand(card.getBrand());
                approved.setApprovedLimit(approvedLimit);
                return approved;
            }).collect(Collectors.toList());

            return new CustomerEvaluation(approvedCards);

        } catch (FeignException.FeignClientException e) {
            int status = e.status();
            if (HttpStatus.NOT_FOUND.value() == status) {
                throw new CustomerDataNotFoundException();
            }
            throw new FeignMicroservicesException(e.getMessage(), status);
        }
    }

    public ProtocoloSolicitacaoCartao solicitarEmissaoDeCartao(DadosSolicitacaoEmissaoCartao dados) {
        try {
            solicitacaoEmissaoCartaoPublisher.solicitarCartao(dados);
            var protocolo = UUID.randomUUID().toString();
            return new ProtocoloSolicitacaoCartao(protocolo);
        } catch (Exception e) {
            throw new ErroSolicitacaoCartaoException(e.getMessage());
        }
    }

}
