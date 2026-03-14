package com.skillsphere.skillexchange.repository;

import com.skillsphere.skillexchange.Entity.CreditTransactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CreditTransactionsRepository extends JpaRepository<CreditTransactions, Long> {

    @Query("SELECT COALESCE(SUM(c.amount), 0) FROM CreditTransactions c WHERE c.user.userId = :userId")
    Long getBalanceByUserId(@Param("userId") Long userId);

    @Query("SELECT c FROM CreditTransactions c WHERE c.user.userId = :userId")
    List<CreditTransactions> findByUserId(@Param("userId") Long userId);
}






