package com.paisaflow.dto;

import java.time.Instant;

public final class Responses {
    private Responses() {}
    public record AccountResponse(Long accountId, String accountHolder, Long balancePaise) {}
    public record BalanceResponse(Long accountId, Long balancePaise) {}
    public record DepositResponse(Long accountId, Long balancePaise) {}
    public record TransferResponse(Long transactionId, Long fromAccountId, Long toAccountId,
                                   Long amountPaise, String transactionType, Instant createdAt) {}
    public record ErrorResponse(String error, String message) {}
}
