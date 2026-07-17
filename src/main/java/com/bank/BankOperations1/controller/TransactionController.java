package com.bank.BankOperations1.controller;

import com.bank.BankOperations1.model.Transactions;
import com.bank.BankOperations1.service.BankTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bank/transactions")
public class TransactionController {
@Autowired
    BankTransactionService bankTransactionsServiceObj;
@PostMapping
public String saveTransactions(@RequestBody Transactions tObj){
    return bankTransactionsServiceObj.saveTransactions(tObj);
}
}
