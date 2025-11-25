package io.github.matheusbruns.mscards.application.representation;

import io.github.matheusbruns.mscards.domain.CustomerCard;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardsPerCustomersResponse {

    private String name;
    private String brand;
    private BigDecimal limitReleased;

    public static CardsPerCustomersResponse fromModel(CustomerCard model) {
        return new CardsPerCustomersResponse(
                model.getCard().getName(),
                model.getCard().getBrand().toString(),
                model.getCardLimit()
        );
    }

}
