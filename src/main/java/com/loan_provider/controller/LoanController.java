package com.loan_provider.controller;

import com.loan_provider.request.LoanRequest;
import com.loan_provider.response.LoanResponse;
import com.loan_provider.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loan")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/{id}")
    public ResponseEntity<LoanResponse> loan(@RequestBody @Valid LoanRequest loanRequest,
                                             @PathVariable Integer id) {
        return ResponseEntity.ok().body(loanService.loan(loanRequest, id));
    }
}
