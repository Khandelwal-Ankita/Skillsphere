package com.skillsphere.skillexchange.dto;

import lombok.Data;

@Data
public class CreateReviewDTO {
    private Long exchangeId;
    private Long reviewerId;
    private Long revieweeId;
    private Integer rating;
    private String reviewComment;
}
