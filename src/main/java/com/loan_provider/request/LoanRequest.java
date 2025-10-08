package com.loan_provider.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record LoanRequest(
        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be positive number")
        BigDecimal loanAmount
) {
}
