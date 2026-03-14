package com.skillsphere.skillexchange.service;

import com.skillsphere.skillexchange.Entity.CreditTransactions;
import com.skillsphere.skillexchange.Entity.Exchanges;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.dto.CreditTransactionDTO;
import com.skillsphere.skillexchange.repository.CreditTransactionsRepository;
import com.skillsphere.skillexchange.repository.ExchangesRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CreditTransactionService {

    private final CreditTransactionsRepository creditRepo;
    private final UsersRepository usersRepo;
    private final ExchangesRepository exchangesRepo;

    public CreditTransactionService(CreditTransactionsRepository creditRepo,
                                    UsersRepository usersRepo,
                                    ExchangesRepository exchangesRepo) {
        this.creditRepo = creditRepo;
        this.usersRepo = usersRepo;
        this.exchangesRepo = exchangesRepo;
    }

    public CreditTransactions createTransaction(CreditTransactionDTO dto) {

        Users user = usersRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Exchanges exchange = null;
        if (dto.getExchangeId() != null) {
            exchange = exchangesRepo.findById(dto.getExchangeId())
                    .orElseThrow(() -> new RuntimeException("Exchange not found"));
        }

        List<String> validTypes = List.of("EARN", "SPEND", "ADJUSTMENT");
        String type = dto.getType().toUpperCase();

        if (!validTypes.contains(type)) {
            throw new RuntimeException("Invalid type. Allowed: EARN, SPEND, ADJUSTMENT");
        }

        CreditTransactions tx = new CreditTransactions();
        tx.setUser(user);
        tx.setExchange(exchange);
        tx.setAmount(dto.getAmount());
        tx.setType(type);
        tx.setTimestamp(LocalDateTime.now());

        return creditRepo.save(tx);
    }

    public void awardCreditsForExchange(Users user, Exchanges exchange) {
        CreditTransactionDTO dto = new CreditTransactionDTO();
        dto.setUserId(user.getUserId());
        dto.setExchangeId(exchange.getExchangeId());
        dto.setAmount(BigDecimal.valueOf(10));
        dto.setType("EARN");

        createTransaction(dto);
    }


    public Long getBalanceForUser(Long userId) {
        return creditRepo.getBalanceByUserId(userId);
    }

    public List<CreditTransactions> getHistoryByUser(Long userId) {
        return creditRepo.findByUserId(userId);
    }

}
