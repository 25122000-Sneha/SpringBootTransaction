package com.transaction.transactiondemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.transaction.transactiondemo.entity.Account;
import com.transaction.transactiondemo.repository.AccountRepository;

import jakarta.transaction.Transactional;

@Service
public class AccountServiceImpl implements AccountService{

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private DebitService debitService;
    
    @Autowired
    private CreditService creditService;

    // @Transactional
    // public void transfer(Long fromId, Long toId, double amount){
    //     Account from = accountRepository.findById(fromId).orElseThrow();
    //     Account to = accountRepository.findById(toId).orElseThrow();

    //     from.setBalance(from.getBalance()-amount);
    //     accountRepository.save(from);

    //     if(amount > 10000){
    //         throw new RuntimeException("Transfer amount exceeded limit of INR 10000");
    //     }

    //     to.setBalance(to.getBalance()+amount);
    //     accountRepository.save(to);
    // }

    //implementation of propagation required
    // 
    
    @Transactional
    public void transfer(Long fromId, Long toId, double amount){
        debitService.debit(fromId, amount);
        creditService.credit(toId, amount);
    }


    public Account createAccount(Account account){
        return accountRepository.save(account);
        
    }
}
