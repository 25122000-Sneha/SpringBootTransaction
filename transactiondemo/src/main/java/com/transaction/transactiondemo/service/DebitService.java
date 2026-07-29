package com.transaction.transactiondemo.service;

public interface DebitService {
    public void debit(Long fromId, double amount);
}
