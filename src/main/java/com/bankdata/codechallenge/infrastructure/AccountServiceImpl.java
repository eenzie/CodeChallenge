package com.bankdata.codechallenge.infrastructure;

import com.bankdata.codechallenge.application.AccountService;
import com.bankdata.codechallenge.domain.Account;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final List<Account> accounts = new ArrayList<>();
    //The id being a primary key, would ideally be a generated UUID, either system or db generated
    //For the purpose of this challenge, the id is simplified
    private long nextId = 1;

    public Account createAccount(String name, double initialBalance) {
        Account account = Account.createAccount(nextId++, name, initialBalance);
        accounts.add(account);
        return account;
    }

    public Account getAccount(long id) {
        //Mocked account
        return Account.createAccount(id, "Jane Doe", 100.0);
    }

    public List<Account> getAllAccounts() {
        return accounts;
    }

    public double getBalance(long accountId) {
        Account account = getAccount(accountId);
        return account.getBalance();
    }

    public void transfer(long fromId, long toId, double amount) {
        Account fromAccount = getAccount(fromId);
        Account toAccount = getAccount(toId);
        try {
            fromAccount.withdraw(amount);
            toAccount.deposit(amount);
            //Mocked transfer
            System.out.println("Mock transfer: " + amount + " from account " + fromId + " to account " + toId);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Transfer failed: " + e.getMessage());
            throw e;
        }
    }
}
