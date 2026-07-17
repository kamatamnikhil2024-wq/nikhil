package com.bank.BankOperations1.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Audited;

@AllArgsConstructor
@Getter
@Setter
@Entity
@Audited.Table(name = "Transactions")
public class Transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    long tId;
    @Column
    double withdrawAmount;
    @Column

    double depositAmount;
    @Column
    double finalBalance;
    @Column
    long accountNumber;

}
