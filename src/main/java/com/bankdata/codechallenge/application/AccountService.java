package com.bankdata.codechallenge.application;

import com.bankdata.codechallenge.domain.Account;
import java.util.List;

public interface AccountService {
    Account createAccount(String name, double initialBalance);
    Account getAccount(long id);
    List<Account> getAllAccounts();
    double getBalance(long accountId);
    void transfer(long fromId, long toId, double amount);
}

