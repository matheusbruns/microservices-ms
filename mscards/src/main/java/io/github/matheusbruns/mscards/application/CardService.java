package io.github.matheusbruns.mscards.application;

import io.github.matheusbruns.mscards.domain.Card;
import io.github.matheusbruns.mscards.infra.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    @Transactional
    public Card save(Card card) {
        return cardRepository.save(card);
    }

    public List<Card> getCardsEqualLowerIncome(Long income) {
        var incomeConverted = BigDecimal.valueOf(income);
        return cardRepository.findByIncomeLessThanEqual(incomeConverted);
    }

}
