package com.loan_provider.controller;

import com.loan_provider.model.User;
import com.loan_provider.request.UserRequest;
import com.loan_provider.response.UserResponse;
import com.loan_provider.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/save")
    public ResponseEntity<User> saveUser(@RequestBody @Valid UserRequest userRequest) {
        return ResponseEntity.ok().body(userService.saveUser(userRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok().body(userService.findById(id));
    }

    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<UserResponse> findByAccountNumber(@PathVariable Long accountNumber) {
        return ResponseEntity.ok().body(userService.findByAccountNumber(accountNumber));
    }
}
