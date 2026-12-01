package com.paisaflow.repository;

import com.paisaflow.entity.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<WalletTransaction, Long> {}
