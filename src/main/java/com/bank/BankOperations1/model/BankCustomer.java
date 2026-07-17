package com.bank.BankOperations1.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "bank")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BankCustomer {
    @Id
    @Column
    long accountNumber;
    @Column
    String name;
    @Column
    long phoneNumber;
    @Column(name = "bank_balance")
    Double BankBalance; }