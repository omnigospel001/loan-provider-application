package com.loan_provider.response;

import java.math.BigDecimal;

public record DepositResponse(
        BigDecimal depositAmount,
        String userId
) {
}
