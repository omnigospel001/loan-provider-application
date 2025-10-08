package com.loan_provider.service;

import com.loan_provider.mapper.Mapper;
import com.loan_provider.model.Deposit;
import com.loan_provider.repository.DepositRepo;
import com.loan_provider.request.DepositRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Transactional
public class DepositService {

    private final DepositRepo depositRepo;
    private final Mapper mapper;

    public Deposit deposit(DepositRequest depositRequest, Integer id) {
        return depositRepo.save(mapper.deposit(depositRequest, id));
    }

}
