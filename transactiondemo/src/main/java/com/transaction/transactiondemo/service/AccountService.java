package com.transaction.transactiondemo.service;

import com.transaction.transactiondemo.entity.Account;

public interface AccountService {
    public void transfer(Long fromId, Long toId, double amount);
    public Account createAccount(Account account);
}
