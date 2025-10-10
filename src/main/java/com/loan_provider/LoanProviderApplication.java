package com.loan_provider;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class LoanProviderApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoanProviderApplication.class, args);
	}

}
