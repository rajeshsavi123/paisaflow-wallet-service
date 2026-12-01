package com.paisaflow;

import com.paisaflow.dto.Requests.TransferRequest;
import com.paisaflow.exception.InsufficientBalanceException;
import com.paisaflow.repository.AccountRepository;
import com.paisaflow.repository.TransactionRepository;
import com.paisaflow.service.AccountService;
import com.paisaflow.service.TransferService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class TransferIntegrationTest {
    @Autowired AccountService accountService;
    @Autowired TransferService transferService;
    @Autowired AccountRepository accounts;
    @Autowired TransactionRepository transactions;
    Long source, destination;

    @BeforeEach void setUp() {
        source=accountService.create("Source").accountId();
        destination=accountService.create("Destination").accountId();
    }

    @Test void successfulTransferPreservesTotal() {
        accountService.deposit(source, 10_000L);
        transferService.transfer(new TransferRequest(source, destination, 4_000L));
        assertEquals(6_000L, accountService.balance(source).balancePaise());
        assertEquals(4_000L, accountService.balance(destination).balancePaise());
        assertEquals(10_000L, accountService.balance(source).balancePaise()+accountService.balance(destination).balancePaise());
    }

    @Test void insufficientBalanceLeavesBothAccountsAndHistoryUnchanged() {
        accountService.deposit(source, 2_000L);
        long count=transactions.count();
        assertThrows(InsufficientBalanceException.class, () -> transferService.transfer(new TransferRequest(source, destination, 3_000L)));
        assertEquals(2_000L, accountService.balance(source).balancePaise());
        assertEquals(0L, accountService.balance(destination).balancePaise());
        assertEquals(count, transactions.count());
    }

    @Test void rejectsSameAccountAndInvalidDeposit() {
        assertThrows(RuntimeException.class, () -> transferService.transfer(new TransferRequest(source, source, 1L)));
        assertThrows(RuntimeException.class, () -> accountService.deposit(source, 0L));
    }
}
