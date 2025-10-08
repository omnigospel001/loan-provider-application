package com.loan_provider.response;


public record UserResponse(
        String id,
        String firstname,
        String lastname,
        String email,
        Long accountNumber
) {
}
