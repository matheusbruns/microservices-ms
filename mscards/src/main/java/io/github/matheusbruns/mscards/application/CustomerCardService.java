package io.github.matheusbruns.mscards.application;

import io.github.matheusbruns.mscards.domain.CustomerCard;
import io.github.matheusbruns.mscards.infra.repository.CustomerCardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerCardService {

    private final CustomerCardRepository customerCardRepository;

    public List<CustomerCard> listCardsByCpf(String cpf) {
        return customerCardRepository.findByCpf(cpf);
    }


}
