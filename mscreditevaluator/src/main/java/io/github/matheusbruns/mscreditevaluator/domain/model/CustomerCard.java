package io.github.matheusbruns.mscreditevaluator.domain.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CustomerCard {

    private String name;
    private String brand;
    private BigDecimal basicLimit;

}