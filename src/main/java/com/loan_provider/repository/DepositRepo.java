package com.loan_provider.repository;

import com.loan_provider.model.Deposit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepositRepo extends JpaRepository<Deposit, Integer> {
}
