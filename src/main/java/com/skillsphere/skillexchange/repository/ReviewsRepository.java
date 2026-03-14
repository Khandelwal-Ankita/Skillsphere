package com.skillsphere.skillexchange.repository;

import com.skillsphere.skillexchange.Entity.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewsRepository extends JpaRepository<Reviews, Long> {
    boolean existsByExchange_ExchangeIdAndReviewer_UserId(Long exchangeId, Long reviewerId);
}


