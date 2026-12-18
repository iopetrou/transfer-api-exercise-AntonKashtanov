package com.bank.transaction.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransferRequest(
        @NotNull String fromAccountId,
        @NotNull String toAccountId,
        @Positive BigDecimal amount,
        @NotNull String currency,
        String description
        ){
}
