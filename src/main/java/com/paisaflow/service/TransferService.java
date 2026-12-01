package com.paisaflow.service;

import com.paisaflow.dto.Requests.TransferRequest;
import com.paisaflow.dto.Responses.TransferResponse;
import com.paisaflow.entity.WalletTransaction;
import com.paisaflow.exception.*;
import com.paisaflow.repository.AccountRepository;
import com.paisaflow.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferService {
    private final AccountRepository accounts;
    private final TransactionRepository transactions;
    public TransferService(AccountRepository accounts, TransactionRepository transactions) { this.accounts=accounts; this.transactions=transactions; }

    @Transactional
    public TransferResponse transfer(TransferRequest request) {
        Long from=request.fromAccountId(), to=request.toAccountId(), amount=request.amountPaise();
        if (from == null || to == null || amount == null || from <= 0 || to <= 0 || amount <= 0)
            throw new BadRequestException("Account IDs and transfer amount must be positive");
        if (from.equals(to)) throw new BadRequestException("Source and destination accounts must differ");
        if (!accounts.existsById(from)) throw new AccountNotFoundException(from);
        if (!accounts.existsById(to)) throw new AccountNotFoundException(to);
        if (accounts.debitIfSufficient(from, amount) != 1) throw new InsufficientBalanceException(from);
        if (accounts.credit(to, amount) != 1) throw new AccountNotFoundException(to);
        WalletTransaction saved=transactions.save(new WalletTransaction(from, to, amount, "TRANSFER"));
        return new TransferResponse(saved.getId(), from, to, amount, saved.getTransactionType(), saved.getCreatedAt());
    }
}
