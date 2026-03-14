package com.skillsphere.skillexchange.service;

import com.skillsphere.skillexchange.Entity.Exchanges;
import com.skillsphere.skillexchange.Entity.Requests;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.dto.ExchangeSummaryDTO;
import com.skillsphere.skillexchange.repository.ExchangesRepository;
import com.skillsphere.skillexchange.repository.RequestsRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExchangeService {

    private final ExchangesRepository exchangesRepository;
    private final RequestsRepository requestsRepository;
    private final UsersRepository usersRepository;

    @Autowired
    private CreditTransactionService creditService;

    public ExchangeService(ExchangesRepository exchangesRepository,
                           RequestsRepository requestsRepository,
                           UsersRepository usersRepository) {
        this.exchangesRepository = exchangesRepository;
        this.requestsRepository = requestsRepository;
        this.usersRepository = usersRepository;
    }

    public Exchanges createExchange(Long requestId, Long providerId, Long receiverId, LocalDate startDate, LocalDate endDate) {
        Requests req = requestsRepository.findById(requestId).orElseThrow();
        Users provider = usersRepository.findById(providerId).orElseThrow();
        Users receiver = usersRepository.findById(receiverId).orElseThrow();

        Exchanges ex = new Exchanges();
        ex.setRequest(req);
        ex.setProvider(provider);
        ex.setReceiver(receiver);
        ex.setStartDate(startDate);
        ex.setEndDate(endDate);
        ex.setStatus("ACTIVE");

        return exchangesRepository.save(ex);
    }

    public Exchanges completeExchange(Long id) {
        Exchanges ex = exchangesRepository.findById(id).orElseThrow();
        ex.setStatus("COMPLETED");
        ex.setEndDate(LocalDate.now());
        exchangesRepository.save(ex);
        creditService.awardCreditsForExchange(ex.getProvider(), ex);
        return ex;
    }

    public Exchanges cancelExchange(Long id) {
        Exchanges ex = exchangesRepository.findById(id).orElseThrow();
        ex.setStatus("CANCELLED");
        return exchangesRepository.save(ex);
    }

    public List<Exchanges> getAllExchanges() {
        return exchangesRepository.findAll();
    }

    public Exchanges getExchange(Long id) {
        return exchangesRepository.findById(id).orElseThrow();
    }

    public List<Exchanges> getExchangesByUser(Long userId) {
        return exchangesRepository.findByProviderUserIdOrReceiverUserId(userId, userId);
    }

    public List<ExchangeSummaryDTO> getExchangeSummariesForUser(Long userId) {
        List<Exchanges> exchanges = exchangesRepository.findByReceiverUserId(userId);

        return exchanges.stream().map(ex -> {
            String skillTitle = ex.getRequest().getTitle();
            String providerName = ex.getProvider().getFullName();
            Long providerId = ex.getProvider().getUserId();
            return new ExchangeSummaryDTO(ex.getExchangeId(), skillTitle, providerName, providerId);
        }).toList();
    }
}
