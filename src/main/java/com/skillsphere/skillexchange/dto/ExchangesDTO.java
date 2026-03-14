package com.skillsphere.skillexchange.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ExchangesDTO {

    private Long exchangeId;
    private Long requestId;
    private Long providerId;
    private Long receiverId;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
}

