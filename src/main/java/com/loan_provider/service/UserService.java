package com.loan_provider.service;

import com.loan_provider.exception.UserNotFoundException;
import com.loan_provider.mapper.Mapper;
import com.loan_provider.model.User;
import com.loan_provider.repository.UserRepo;
import com.loan_provider.request.UserRequest;
import com.loan_provider.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final Mapper mapper;
    private final UserRepo userRepo;

    public User saveUser(UserRequest userRequest) {
        return userRepo.save(mapper.saveUser(userRequest));
    }

    public UserResponse findById(Integer id) {
        return userRepo.findById(id).map(mapper::findById)
                .orElseThrow(() -> new UserNotFoundException("User not registered"));
    }

    public UserResponse findByAccountNumber(Long accountNumber) {
        return userRepo.findByAccountNumber(accountNumber).map(mapper::findByAccountNumber)
                .orElseThrow(() -> new UserNotFoundException("User not registered"));
    }
}
