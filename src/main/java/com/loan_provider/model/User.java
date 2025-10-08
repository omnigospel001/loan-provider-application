package com.loan_provider.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "user_table")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private Long accountNumber;

    @OneToMany(mappedBy = "user")
    private List<Loan> loan;

    @OneToMany(mappedBy = "user")
    private List<Deposit> deposits;

}
