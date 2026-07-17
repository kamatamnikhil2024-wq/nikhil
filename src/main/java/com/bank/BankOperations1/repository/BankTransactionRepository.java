package com.bank.BankOperations1.repository;


import com.bank.BankOperations1.model.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankTransactionRepository extends JpaRepository<Transactions,Long> {
}



