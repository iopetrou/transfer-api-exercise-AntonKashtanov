package com.bank.transaction.service.implementation;

import com.bank.transaction.dto.TransferRequest;
import com.bank.transaction.dto.TransferResponse;
import com.bank.transaction.entity.AccountEntity;
import com.bank.transaction.entity.TransactionEntity;
import com.bank.transaction.repository.AccountRepository;
import com.bank.transaction.repository.TransactionRepository;
import com.bank.transaction.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpServerErrorException;

@Service
@RequiredArgsConstructor
public class DefaultTransferService implements TransferService {

    private final AccountRepository accountRepository;

    private final TransactionRepository transactionRepository;

    private final static String SUCCESS = "SUCCESS";

    private final static String FAILED = "FAILED";

    @Override
    @Transactional
    public TransferResponse transfer(String idempotencyKey, TransferRequest transferRequest) {
        if (!StringUtils.hasText(idempotencyKey)) {
            throw new IllegalArgumentException("Provide idempotencyKey");
        }

        var transactionEntityOptional = transactionRepository.findById(idempotencyKey);
        if (transactionEntityOptional.isPresent()) {
            var transactionEntity = transactionEntityOptional.get();
            return new TransferResponse(
                    transactionEntity.getTransactionId(),
                    transactionEntity.getStatus(),
                    transactionEntity.getDescription()
            );
        }

        if (transferRequest.fromAccountId().equals(transferRequest.toAccountId())) {
            transactionRepository.save(
                    TransactionEntity.builder()
                            .transactionId(idempotencyKey)
                            .fromAccountId(transferRequest.fromAccountId())
                            .toAccountId(transferRequest.toAccountId())
                            .amount(transferRequest.amount())
                            .currency(transferRequest.currency())
                            .description(transferRequest.description())
                            .status(TransactionEntity.TransferStatus.FAILED)
                            .build()
            );
            throw new IllegalArgumentException("Can't transfer money to yourself");
        }
        String firstAccount;
        String secondAccount;
        if (transferRequest.fromAccountId().compareTo(transferRequest.toAccountId()) > 0) {
            firstAccount = transferRequest.fromAccountId();
            secondAccount = transferRequest.toAccountId();
        } else {
            firstAccount = transferRequest.toAccountId();
            secondAccount = transferRequest.fromAccountId();
        }
        var firstAccountEntity = accountRepository.findByIdWithLock(firstAccount)
                .orElseThrow(() -> new HttpServerErrorException(HttpStatus.NOT_FOUND));

        var secondAccountEntity = accountRepository.findByIdWithLock(secondAccount)
                .orElseThrow(() -> new HttpServerErrorException(HttpStatus.NOT_FOUND));

        AccountEntity fromAccountEntity;
        AccountEntity toAccountEntity;
        if (transferRequest.fromAccountId().equals(firstAccountEntity.getAccountId())) {
            fromAccountEntity = firstAccountEntity;
            toAccountEntity = secondAccountEntity;
        } else {
            fromAccountEntity = secondAccountEntity;
            toAccountEntity = firstAccountEntity;
        }

        if (fromAccountEntity.getBalance().compareTo(transferRequest.amount()) < 0) {
            throw new HttpServerErrorException(
                    HttpStatus.BAD_REQUEST,
                    "fromAccount not enough money"
            );
        }
        fromAccountEntity.setBalance(
                fromAccountEntity.getBalance()
                        .subtract(transferRequest.amount())
        );

        toAccountEntity.setBalance(
                toAccountEntity.getBalance()
                        .add(transferRequest.amount())
        );
        return new TransferResponse(
                idempotencyKey,
                TransactionEntity.TransferStatus.COMPLETED,
                null
        );
    }
}
