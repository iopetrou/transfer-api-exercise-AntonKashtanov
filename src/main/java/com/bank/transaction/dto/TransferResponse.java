package com.bank.transaction.dto;

import com.bank.transaction.entity.TransactionEntity;

public record TransferResponse(String transactionId, TransactionEntity.TransferStatus status, String reason) {
}
