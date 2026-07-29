package com.transaction.transactiondemo.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.transaction.transactiondemo.entity.Account;
import com.transaction.transactiondemo.repository.AccountRepository;



@Service
public class DebitServiceImpl implements DebitService{

    @Autowired
    private AccountRepository accountRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void debit(Long fromId, double amount){
        Account from = accountRepository.findById(fromId).orElseThrow();
        from.setBalance(from.getBalance()-amount);
        accountRepository.save(from);
    }
    
}
