package io.github.matheusbruns.mscards.application;

import io.github.matheusbruns.mscards.application.representation.CardSaveRequest;
import io.github.matheusbruns.mscards.application.representation.CardsPerCustomersResponse;
import io.github.matheusbruns.mscards.domain.Card;
import io.github.matheusbruns.mscards.domain.CustomerCard;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("cards")
@RequiredArgsConstructor
public class CardsController {

    private final CardService cardService;
    private final CustomerCardService customerCardService;

    @GetMapping
    public String status() {
        return "ok";
    }

    @PostMapping
    public ResponseEntity save(@RequestBody CardSaveRequest request) {
        Card card = request.toModel();
        cardService.save(card);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping(params = "income")
    public ResponseEntity<List<Card>> getCardsIncomeUntil(@RequestParam("income") Long income) {
        List<Card> cards = cardService.getCardsEqualLowerIncome(income);
        return ResponseEntity.ok(cards);
    }

    @GetMapping("/get-cards-by-cpf")
    public ResponseEntity<List<CardsPerCustomersResponse>> getCardsByCustomer(@RequestParam("cpf") String cpf) {
        List<CustomerCard> list = customerCardService.listCardsByCpf(cpf);
        List<CardsPerCustomersResponse> resultList = list.stream()
                .map(CardsPerCustomersResponse::fromModel)
                .collect(Collectors.toList());

        return ResponseEntity.ok(resultList);
    }

}
