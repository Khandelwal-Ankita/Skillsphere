package com.skillsphere.skillexchange.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ExchangeSummaryDTO {
    private Long exchangeId;
    private String skillTitle;
    private String providerName;
    private Long providerId;
}
