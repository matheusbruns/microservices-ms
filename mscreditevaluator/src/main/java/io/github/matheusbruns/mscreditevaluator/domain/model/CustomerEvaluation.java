package io.github.matheusbruns.mscreditevaluator.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class CustomerEvaluation {

    private List<ApprovedCard> cards = new ArrayList<>();

}
