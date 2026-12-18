package com.bank.transaction.service;

import com.bank.transaction.dto.TransferRequest;
import com.bank.transaction.dto.TransferResponse;

public interface TransferService {

    TransferResponse transfer(String idempotencyKey, TransferRequest transferRequest);

}
