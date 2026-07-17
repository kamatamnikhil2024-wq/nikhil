package com.bank.BankOperations1.service;
import com.bank.BankOperations1.model.BankCustomer;
import com.bank.BankOperations1.model.Transactions;
import com.bank.BankOperations1.repository.BankAccountRepository;
import com.bank.BankOperations1.repository.BankTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BankTransactionService {
    @Autowired
    BankTransactionRepository repoObj;
    @Autowired
    BankTransactionRepository bankAccountRepository;
    public String saveTransactions(Transactions tObj){
        repoObj.save(tObj);
        return "Saved";
    }
    private  void getBalance(long accountNumber){
        Optional<BankCustomer> bankObj=bankAccountRepository.findById(accountNumber);
        BankCustomer bCustomer
    }
}