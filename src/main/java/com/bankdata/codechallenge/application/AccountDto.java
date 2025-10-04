package com.bankdata.codechallenge.application;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class AccountDto {
    private long id;
    private String name;
    private double balance;
}