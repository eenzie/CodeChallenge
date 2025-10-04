package com.bankdata.codechallenge.application;

import lombok.Data;

@Data
public class TransferDto {
    private Long fromId;
    private Long toId;
    private double amount;
}
