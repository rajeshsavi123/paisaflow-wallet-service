package com.paisaflow.dto;

import jakarta.validation.constraints.*;

public final class Requests {
    private Requests() {}
    public record CreateAccountRequest(@NotBlank @Size(max=120) String accountHolder) {}
    public record DepositRequest(@NotNull @Positive Long amountPaise) {}
    public record TransferRequest(@NotNull @Positive Long fromAccountId,
                                 @NotNull @Positive Long toAccountId,
                                 @NotNull @Positive Long amountPaise) {}
}
