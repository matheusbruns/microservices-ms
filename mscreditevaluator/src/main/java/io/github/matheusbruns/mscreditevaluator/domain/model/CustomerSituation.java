package io.github.matheusbruns.mscreditevaluator.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerSituation {

    private CustomerData customer;
    private List<CustomerCard> customerCards = new ArrayList<>();

}
