package com.skillsphere.skillexchange.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CreditTransactionDTO {
    private Long userId;
    private Long exchangeId;
    private BigDecimal amount;
    private String type;
}

