package com.bankdata.codechallenge.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTests {

    @Test
    void depositIncreasesBalance() {
        Account account = Account.createAccount(1, "John", 100);
        account.deposit(50);
        assertThat(account.getBalance()).isEqualTo(150);
    }

    @Test
    void withdrawDecreasesBalance() {
        Account account = Account.createAccount(1, "Jane", 200);
        account.withdraw(50);
        assertThat(account.getBalance()).isEqualTo(150);
    }

    @Test
    void withdrawThrowsExceptionWhenInsufficientFunds() {
        Account account = Account.createAccount(1, "Jane", 100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(200));
    }
}
