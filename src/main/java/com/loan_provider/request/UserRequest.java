package com.loan_provider.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class UserRequest {

    @NotNull(message = "User firstname is required")
    private String firstname;
    @NotNull(message = "User lastname is required")
    private String lastname;
    @NotNull(message = "User Email is required")
    @Email(message = "User Email is not a valid email address")
    private String email;
    @NotNull(message = "User password is required")
    private String password;

}
