package com.skillsphere.skillexchange.controller;

import com.skillsphere.skillexchange.Entity.Exchanges;
import com.skillsphere.skillexchange.dto.ExchangeSummaryDTO;
import com.skillsphere.skillexchange.dto.ExchangesDTO;
import com.skillsphere.skillexchange.service.ExchangeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/exchanges")
public class ExchangeController {

    private final ExchangeService exchangeService;

    public ExchangeController(ExchangeService exchangeService) {
        this.exchangeService = exchangeService;
    }

    @PostMapping
    public ExchangesDTO createExchange(@RequestBody ExchangesDTO dto) {
        Exchanges ex = exchangeService.createExchange(
                dto.getRequestId(),
                dto.getProviderId(),
                dto.getReceiverId(),
                dto.getStartDate(),
                dto.getEndDate()
        );
        return mapToDTO(ex);
    }

    @PutMapping("/{id}/complete")
    public ExchangesDTO completeExchange(@PathVariable Long id) {
        return mapToDTO(exchangeService.completeExchange(id));
    }

    @PutMapping("/{id}/cancel")
    public ExchangesDTO cancelExchange(@PathVariable Long id) {
        return mapToDTO(exchangeService.cancelExchange(id));
    }

    @GetMapping
    public List<ExchangesDTO> getAll() {
        return exchangeService.getAllExchanges()
                .stream().map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ExchangesDTO getById(@PathVariable Long id) {
        return mapToDTO(exchangeService.getExchange(id));
    }

    @GetMapping("/user/{id}")
    public List<ExchangesDTO> getByUserId(@PathVariable Long id) {
        return exchangeService.getExchangesByUser(id)
                .stream().map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/user/{userId}/summary")
    public List<ExchangeSummaryDTO> getExchangeSummaries(@PathVariable Long userId) {
        return exchangeService.getExchangeSummariesForUser(userId);
    }

    private ExchangesDTO mapToDTO(Exchanges ex) {
        ExchangesDTO dto = new ExchangesDTO();
        dto.setExchangeId(ex.getExchangeId());
        dto.setRequestId(ex.getRequest().getRequestId());
        dto.setProviderId(ex.getProvider().getUserId());
        dto.setReceiverId(ex.getReceiver().getUserId());
        dto.setStatus(ex.getStatus());
        dto.setStartDate(ex.getStartDate());
        dto.setEndDate(ex.getEndDate());
        return dto;
    }
}
