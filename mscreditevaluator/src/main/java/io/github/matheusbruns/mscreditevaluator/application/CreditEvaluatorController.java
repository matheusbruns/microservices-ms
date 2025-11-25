package io.github.matheusbruns.mscreditevaluator.application;

import io.github.matheusbruns.mscreditevaluator.application.exception.CustomerDataNotFoundException;
import io.github.matheusbruns.mscreditevaluator.application.exception.ErroSolicitacaoCartaoException;
import io.github.matheusbruns.mscreditevaluator.application.exception.FeignMicroservicesException;
import io.github.matheusbruns.mscreditevaluator.domain.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("credit-evaluator")
@RequiredArgsConstructor
public class CreditEvaluatorController {

    private final CreditEvaluatorService creditEvaluatorService;

    @GetMapping
    public String status() {
        return "ok";
    }

    @GetMapping("customer-situation")
    public ResponseEntity getCustomerSituation(@RequestParam("cpf") String cpf) {
        try {
            CustomerSituation customerSituation = creditEvaluatorService.getCustomerSituation(cpf);
            return ResponseEntity.ok(customerSituation);
        } catch (CustomerDataNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (FeignMicroservicesException e) {
            return ResponseEntity.status(HttpStatus.resolve(e.getStatus())).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity EvaluateCredit(@RequestBody EvaluateCreditData data) {
        try {
            CustomerEvaluation customerEvaluation = creditEvaluatorService.doEvaluation(data.getCpf(), data.getIncome());

            return ResponseEntity.ok(customerEvaluation);
        } catch (CustomerDataNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (FeignMicroservicesException e) {
            return ResponseEntity.status(HttpStatus.resolve(e.getStatus())).body(e.getMessage());
        }
    }

    @PostMapping("solicitacoes-cartao")
    public ResponseEntity solicitarCartao(@RequestBody DadosSolicitacaoEmissaoCartao dados) {
        try {
            ProtocoloSolicitacaoCartao protocoloSolicitacaoCartao = creditEvaluatorService.solicitarEmissaoDeCartao(dados);
            return ResponseEntity.ok(protocoloSolicitacaoCartao);
        } catch (ErroSolicitacaoCartaoException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

}
