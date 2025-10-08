package com.loan_provider.controller;

import com.loan_provider.model.Deposit;
import com.loan_provider.request.DepositRequest;
import com.loan_provider.service.DepositService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/deposit")
@RequiredArgsConstructor
public class DepositController {

    private final DepositService depositService;

    @PostMapping("/{id}")
    public ResponseEntity<Deposit> saveUser(@RequestBody @Valid DepositRequest depositRequest,
                                            @PathVariable Integer id) {
        return ResponseEntity.ok().body(depositService.deposit(depositRequest, id));
    }

}
