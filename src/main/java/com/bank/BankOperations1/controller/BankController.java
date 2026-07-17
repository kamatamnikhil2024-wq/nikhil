package com.bank.BankOperations1.controller;

import com.bank.BankOperations1.model.BankCustomer;
import com.bank.BankOperations1.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bank")
public class BankController {
    @Autowired
    BankAccountService bankAccountServiceObj;
    @PostMapping
    public void createAccount(@RequestBody BankCustomer customerObj){
        bankAccountServiceObj.createAccount(customerObj);
    }
    @PutMapping
    public void updateAccount(@RequestBody BankCustomer customerObj){
        bankAccountServiceObj.updateAccount(customerObj);
    }
    @GetMapping("/getbalance/{accountNumber}")
    public double getBankBalance(@PathVariable long accountNumber){
       return  bankAccountServiceObj.getBankBalance(accountNumber);
    }
}
