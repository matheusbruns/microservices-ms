package io.github.matheusbruns.mscards.application.representation;

import io.github.matheusbruns.mscards.domain.Card;
import io.github.matheusbruns.mscards.domain.CardBrand;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CardSaveRequest {

    private String name;
    private CardBrand brand;
    private BigDecimal income;
    private BigDecimal limit;


    public Card toModel() {
        return new Card(name, brand, income, limit);
    }

}
