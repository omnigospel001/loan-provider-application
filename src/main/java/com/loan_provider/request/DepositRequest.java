package com.loan_provider.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class DepositRequest {

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive number")
    private BigDecimal depositAmount;

}
