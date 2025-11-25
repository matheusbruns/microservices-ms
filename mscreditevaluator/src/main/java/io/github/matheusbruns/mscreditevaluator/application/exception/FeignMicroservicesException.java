package io.github.matheusbruns.mscreditevaluator.application.exception;

import lombok.Getter;

public class FeignMicroservicesException extends Exception {

    @Getter
    private Integer status;

    public FeignMicroservicesException(String msg, Integer status) {
        super(msg);
        this.status = status;
    }

}
