package com.loan_provider.service;


import com.loan_provider.exception.LoanAmountAmountException;
import com.loan_provider.exception.UserNotFoundException;
import com.loan_provider.repository.LoanRepo;
import com.loan_provider.repository.UserRepo;
import com.loan_provider.request.LoanRequest;
import com.loan_provider.response.LoanResponse;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class LoanService {

    private final UserRepo userRepo;
    private final EntityManager entityManager;

    private static final Integer SUPER_USER_DEPOSIT_ID = 1;
    private static final Integer SUPER_USER_ID = 1;


    public LoanResponse loan(LoanRequest loanRequest, Integer id) {

        var user = userRepo.findById(id).
               orElseThrow(() -> new UserNotFoundException("User not found"));

        //I just check if Super User has such amount the user is requesting to loan
        isLoanAmountGreaterThanSuperUserAmount(loanRequest);

        //Super User is debited here
        Query query = entityManager.createNativeQuery("UPDATE deposit SET deposit_amount = deposit_amount - "+ loanRequest.loanAmount() +" WHERE id =:id AND user_id =:user_id");
        query.setParameter("id", SUPER_USER_DEPOSIT_ID);
        query.setParameter("user_id", SUPER_USER_ID);

        query.executeUpdate();

        //Loan request is granted and sent to the user who requested it
        Query insertIntoLoanTable = entityManager.createNativeQuery("INSERT INTO loan (loan_amount, user_id, create_date) VALUES(:loan_amount, :user_id, :create_date) " ) ;

        insertIntoLoanTable.setParameter("loan_amount", loanRequest.loanAmount());
        insertIntoLoanTable.setParameter("user_id", user.getId());
        insertIntoLoanTable.setParameter("create_date", LocalDateTime.now());

        insertIntoLoanTable.executeUpdate();

        return new LoanResponse(
                loanRequest.loanAmount(),
                "Your account has been credited successfully"
        );

    }


    public void isLoanAmountGreaterThanSuperUserAmount(LoanRequest loanRequest) {

        Query query  =  entityManager.createNativeQuery("SELECT SUM(deposit_amount) FROM deposit WHERE id =:id AND user_id =:user_id" );
        query.setParameter("id", SUPER_USER_DEPOSIT_ID);
        query.setParameter("user_id", SUPER_USER_ID);

        double superUserAmount = ((BigDecimal) query.getSingleResult()).doubleValue();

        double loanAmount = loanRequest.loanAmount().doubleValue();

        if (loanAmount >= superUserAmount){
            throw new LoanAmountAmountException("Laon amount is too high, try lesser amount");
        }

    }
}
