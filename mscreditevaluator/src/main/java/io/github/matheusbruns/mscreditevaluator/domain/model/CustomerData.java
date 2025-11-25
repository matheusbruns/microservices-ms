package io.github.matheusbruns.mscreditevaluator.domain.model;

import lombok.Data;

@Data
public class CustomerData {

    private Long id;

    private String cpf;

    private String name;

    private Integer age;

    public CustomerData(String cpf, String name, Integer age) {
        this.cpf = cpf;
        this.name = name;
        this.age = age;
    }

}
