package io.github.matheusbruns.mscustomers.application;

import io.github.matheusbruns.mscustomers.domain.Customer;
import io.github.matheusbruns.mscustomers.infra.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    @Transactional
    public Customer save(Customer customer) {
        return this.getByCPF(customer.getCpf())
                .orElseGet(() -> this.customerRepository.save(customer));
    }

    public Optional<Customer> getByCPF(String cpf) {
        return this.customerRepository.findByCpf(cpf);
    }

}
