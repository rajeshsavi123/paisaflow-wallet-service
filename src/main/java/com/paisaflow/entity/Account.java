package com.paisaflow.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String accountHolder;
    @Column(nullable = false)
    private Long balancePaise = 0L;
    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Account() {}
    public Account(String accountHolder) { this.accountHolder = accountHolder; }
    public Long getId() { return id; }
    public String getAccountHolder() { return accountHolder; }
    public Long getBalancePaise() { return balancePaise; }
    public Instant getCreatedAt() { return createdAt; }
}
