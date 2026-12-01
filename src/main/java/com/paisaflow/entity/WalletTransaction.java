package com.paisaflow.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "wallet_transactions")
public class WalletTransaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fromAccountId;
    private Long toAccountId;
    @Column(nullable = false)
    private Long amountPaise;
    @Column(nullable = false, length = 20)
    private String transactionType;
    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected WalletTransaction() {}
    public WalletTransaction(Long fromAccountId, Long toAccountId, Long amountPaise, String transactionType) {
        this.fromAccountId = fromAccountId; this.toAccountId = toAccountId;
        this.amountPaise = amountPaise; this.transactionType = transactionType;
    }
    public Long getId() { return id; }
    public Long getFromAccountId() { return fromAccountId; }
    public Long getToAccountId() { return toAccountId; }
    public Long getAmountPaise() { return amountPaise; }
    public String getTransactionType() { return transactionType; }
    public Instant getCreatedAt() { return createdAt; }
}
