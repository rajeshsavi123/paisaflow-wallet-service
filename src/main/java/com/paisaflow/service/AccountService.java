package com.paisaflow.service;

import com.paisaflow.dto.Requests.CreateAccountRequest;
import com.paisaflow.dto.Responses.*;
import com.paisaflow.entity.Account;
import com.paisaflow.entity.WalletTransaction;
import com.paisaflow.exception.AccountNotFoundException;
import com.paisaflow.exception.BadRequestException;
import com.paisaflow.repository.AccountRepository;
import com.paisaflow.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
    private final AccountRepository accounts;
    private final TransactionRepository transactions;
    public AccountService(AccountRepository accounts, TransactionRepository transactions) { this.accounts=accounts; this.transactions=transactions; }

    @Transactional
    public AccountResponse create(String holder) {
        Account a = accounts.save(new Account(holder));
        return new AccountResponse(a.getId(), a.getAccountHolder(), 0L);
    }

    @Transactional
    public DepositResponse deposit(Long id, Long amount) {
        if (amount == null || amount <= 0) throw new BadRequestException("Deposit amount must be greater than zero");
        if (!accounts.existsById(id)) throw new AccountNotFoundException(id);
        if (accounts.credit(id, amount) != 1) throw new AccountNotFoundException(id);
        transactions.save(new WalletTransaction(null, id, amount, "DEPOSIT"));
        return new DepositResponse(id, accounts.findById(id).orElseThrow(() -> new AccountNotFoundException(id)).getBalancePaise());
    }

    @Transactional(readOnly=true)
    public BalanceResponse balance(Long id) {
        Account a = accounts.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
        return new BalanceResponse(id, a.getBalancePaise());
    }
}
