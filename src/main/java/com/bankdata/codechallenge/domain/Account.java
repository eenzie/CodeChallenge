package com.bankdata.codechallenge.domain;

public class Account {
    private final Long id; //final is a constant equiv.
    private final String name;
    private double balance;

    //Private constructor
    private Account(long id, String name, double initialBalance) {
        this.id = id;
        this.name = name;
        this.balance = initialBalance;
    }

    // Getters
    public long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getBalance() {
        return balance;
    }

    //Factory method with validation
    public static Account createAccount(long id, String name, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        return new Account(id, name, initialBalance);
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if(amount > balance) throw new IllegalArgumentException("Insufficient funds");
        this.balance -= amount;
    }
}
