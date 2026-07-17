package com.bank.BankOperations1.repository;


import com.bank.BankOperations1.model.BankCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BankAccountRepository extends JpaRepository<BankCustomer, Long> {
    @Query(value="select bank_balance from bank where account_number=:acc",nativeQuery = true)
    Double getBankBalance(@Param("acc") long accountNumber);

    @Query(value = "update bank set bank_balance=:balance", nativeQuery = true)
    String updateBalance(@Param("balance") double newBalance);


}
