package com.skillsphere.skillexchange.repository;

import com.skillsphere.skillexchange.Entity.Exchanges;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExchangesRepository extends JpaRepository<Exchanges, Long> {


    List<Exchanges> findByProviderUserIdOrReceiverUserId(Long providerId, Long receiverId);


    List<Exchanges> findByReceiverUserId(Long userId);


    List<Exchanges> findByReceiver_UserIdAndStatus(Long userId, String status);
}

