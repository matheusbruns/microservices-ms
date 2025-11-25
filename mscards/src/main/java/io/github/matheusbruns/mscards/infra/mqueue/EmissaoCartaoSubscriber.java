package io.github.matheusbruns.mscards.infra.mqueue;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.matheusbruns.mscards.domain.Card;
import io.github.matheusbruns.mscards.domain.CustomerCard;
import io.github.matheusbruns.mscards.domain.DadosSolicitacaoEmissaoCartao;
import io.github.matheusbruns.mscards.infra.repository.CardRepository;
import io.github.matheusbruns.mscards.infra.repository.CustomerCardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmissaoCartaoSubscriber {

    private final CardRepository cardRepository;
    private final CustomerCardRepository customerCardRepository;


    @RabbitListener(queues = "${mq.queues.emissao-cartoes}")
    public void receberSolicitacaoEmissao(@Payload String payload) {

        try {
            var mapper = new ObjectMapper();
            DadosSolicitacaoEmissaoCartao dados = mapper.readValue(payload, DadosSolicitacaoEmissaoCartao.class);
            Card card = cardRepository.findById(dados.getIdCartao()).orElseThrow();
            CustomerCard customerCard = new CustomerCard();
            customerCard.setCard(card);
            customerCard.setCpf(dados.getCpf());
            // com problema nesse limite aqui
            customerCard.setCardLimit(dados.getLimiteLiberado());

            customerCardRepository.save(customerCard);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

    }

}
