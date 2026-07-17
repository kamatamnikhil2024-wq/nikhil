package com.bank.BankOperations1.service;
import com.bank.BankOperations1.model.BankCustomer;
import com.bank.BankOperations1.repository.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BankAccountService {
    @Autowired
    BankAccountRepository repoObj;
    public void createAccount(BankCustomer customerObj){
        repoObj.save(customerObj);
    }
    public void updateAccount(BankCustomer customerObj){
       Optional<BankCustomer>bankObj= repoObj.findById(customerObj.getAccountNumber());
       BankCustomer bb=bankObj.get();
       bb.setBankBalance(customerObj.getBankBalance());
       bb.setName(customerObj.getName());
       bb.setPhoneNumber(customerObj.getPhoneNumber());
       repoObj.save(bb);
    }
    public void updateBankBalance(long accountNumber){
    }
    public Double getBankBalance(long accountNumber){
     return repoObj.getBankBalance(accountNumber);

    }

}
