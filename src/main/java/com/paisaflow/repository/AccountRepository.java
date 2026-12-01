package com.paisaflow.repository;

import com.paisaflow.entity.Account;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = "UPDATE accounts SET balance_paise = balance_paise + :amount WHERE id = :id", nativeQuery = true)
    int credit(@Param("id") Long id, @Param("amount") Long amount);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = "UPDATE accounts SET balance_paise = balance_paise - :amount WHERE id = :id AND balance_paise >= :amount", nativeQuery = true)
    int debitIfSufficient(@Param("id") Long id, @Param("amount") Long amount);
}
