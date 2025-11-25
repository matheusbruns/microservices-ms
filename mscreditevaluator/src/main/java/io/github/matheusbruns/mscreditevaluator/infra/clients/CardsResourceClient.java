package io.github.matheusbruns.mscreditevaluator.infra.clients;

import io.github.matheusbruns.mscreditevaluator.domain.model.Card;
import io.github.matheusbruns.mscreditevaluator.domain.model.CustomerCard;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(value = "mscards", path = "/cards")
public interface CardsResourceClient {

    @GetMapping("/get-cards-by-cpf")
    public ResponseEntity<List<CustomerCard>> getCardsByCustomer(@RequestParam("cpf") String cpf);

    @GetMapping(params = "/income")
    public ResponseEntity<List<Card>> getCardsIncomeUntil(@RequestParam("income") Long income);

}
