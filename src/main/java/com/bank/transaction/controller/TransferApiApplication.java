package com.bank.transaction.controller;

import com.bank.transaction.dto.ErrorResponse;
import com.bank.transaction.dto.TransferRequest;
import com.bank.transaction.dto.TransferResponse;
import com.bank.transaction.service.TransferService;
import com.bank.transaction.service.TransferService.TransferResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class TransferApiApplication {

    private final TransferService transferService;

    @PostMapping(path = "/api/v1/transactions/transfer")
    public TransferResponse transfer(
            @RequestHeader("X-Idempotency-Key") String idempotencyKey,
            TransferRequest transferRequest
    ) {
        return transferService.transfer(idempotencyKey, transferRequest);
    }

}
