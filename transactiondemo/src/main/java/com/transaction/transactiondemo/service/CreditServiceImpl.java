package com.transaction.transactiondemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.stereotype.Service;

import com.transaction.transactiondemo.entity.Account;
import com.transaction.transactiondemo.repository.AccountRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class CreditServiceImpl implements CreditService{
    
    @Autowired
    private AccountRepository accountRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void credit(Long toId, double amount){

        
            if(amount > 10000){
            throw new RuntimeException("Credit limit exceeded 10000, credit failed!");
        }
        Account to = accountRepository.findById(toId).orElseThrow();
        to.setBalance(to.getBalance()+amount);
        accountRepository.save(to);
        
        
    }
}
