package com.paisaflow.controller;

import com.paisaflow.dto.Requests.*;
import com.paisaflow.dto.Responses.*;
import com.paisaflow.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService service;
    public AccountController(AccountService service) { this.service=service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@Valid @RequestBody CreateAccountRequest request) { return service.create(request.accountHolder()); }
    @PostMapping("/{accountId}/deposit")
    public DepositResponse deposit(@PathVariable Long accountId, @Valid @RequestBody DepositRequest request) { return service.deposit(accountId, request.amountPaise()); }
    @GetMapping("/{accountId}/balance")
    public BalanceResponse balance(@PathVariable Long accountId) { return service.balance(accountId); }
}
