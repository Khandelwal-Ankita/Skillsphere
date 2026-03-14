package com.skillsphere.skillexchange.mapper;

import com.skillsphere.skillexchange.Entity.Exchanges;
import com.skillsphere.skillexchange.dto.ExchangesDTO;

public class ExchangeMapper {

    public static ExchangesDTO toDTO(Exchanges exchange) {
        ExchangesDTO dto = new ExchangesDTO();
        dto.setExchangeId(exchange.getExchangeId());
        dto.setRequestId(exchange.getRequest().getRequestId());
        dto.setProviderId(exchange.getProvider().getUserId());
        dto.setReceiverId(exchange.getReceiver().getUserId());
        dto.setStatus(exchange.getStatus());
        dto.setStartDate(exchange.getStartDate());
        dto.setEndDate(exchange.getEndDate());
        return dto;
    }

    public static Exchanges toEntity(ExchangesDTO dto) {
        Exchanges ex = new Exchanges();
        ex.setExchangeId(dto.getExchangeId());
        ex.setStatus(dto.getStatus());
        ex.setStartDate(dto.getStartDate());
        ex.setEndDate(dto.getEndDate());
        return ex;
    }
}
