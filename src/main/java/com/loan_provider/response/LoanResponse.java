package com.loan_provider.response;

import java.math.BigDecimal;

public record LoanResponse(
        BigDecimal loanAmount,
        String message
) {
}
