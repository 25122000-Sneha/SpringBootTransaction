package com.transaction.transactiondemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.transaction.transactiondemo.dto.TransferRequestDTO;
import com.transaction.transactiondemo.entity.Account;
import com.transaction.transactiondemo.service.AccountService;

@RestController
public class AccountController {
    
    @Autowired
    private AccountService accountService;

    @PostMapping("/transfer")
    public ResponseEntity<String> transferAmount(@RequestBody TransferRequestDTO transferRequest){
        accountService.transfer(transferRequest.getFromId(), transferRequest.getToId(), transferRequest.getAmount());
        return new ResponseEntity<>("Amount transferred successfully", HttpStatus.OK);
    }

    @PostMapping("/account")
    public ResponseEntity<Account> createAccount(@RequestBody Account account){
        return new ResponseEntity<>(accountService.createAccount(account), HttpStatus.CREATED);
    }
}
