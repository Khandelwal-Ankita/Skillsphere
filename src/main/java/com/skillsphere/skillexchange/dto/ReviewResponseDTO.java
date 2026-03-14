package com.skillsphere.skillexchange.dto;
import lombok.AllArgsConstructor;

import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ReviewResponseDTO {
    private Long reviewId;
    private Long exchangeId;

    private Long reviewerId;
    private String reviewerName;

    private Long revieweeId;
    private String revieweeName;

    private Integer rating;
    private String reviewComment;

    private LocalDateTime timestamp;
}
