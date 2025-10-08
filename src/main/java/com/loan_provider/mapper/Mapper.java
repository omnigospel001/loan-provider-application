package com.loan_provider.mapper;

import com.loan_provider.exception.UserNotFoundException;
import com.loan_provider.model.Deposit;
import com.loan_provider.model.User;
import com.loan_provider.repository.UserRepo;
import com.loan_provider.request.DepositRequest;
import com.loan_provider.request.UserRequest;
import com.loan_provider.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class Mapper {

    private final UserRepo userRepo;
    
    public User saveUser(UserRequest userRequest) {
        
        return User.builder()
                .firstName(userRequest.getFirstname())
                .lastName(userRequest.getLastname())
                .email(userRequest.getEmail())
                .password(userRequest.getPassword())
                .accountNumber(generateAccountNumber())
                .build();
    }

    public UserResponse findById(User user) {
        return new UserResponse(
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPassword(),
                generateAccountNumber()
        );
    }

    public UserResponse findByAccountNumber(User user) {
        return new UserResponse(
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPassword(),
                generateAccountNumber()
        );
    }

    public long generateAccountNumber(){

        return (long) Math.
                floor(Math.random() * 9_000_000_000L) +
                1_000_000_000L;
    }

    public Deposit deposit(DepositRequest depositRequest, Integer id) {

        var user = userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return Deposit.builder()
                .depositAmount(depositRequest.getDepositAmount())
                .user(user)
                .createdDate(LocalDateTime.now())
                .build();
    }
}
