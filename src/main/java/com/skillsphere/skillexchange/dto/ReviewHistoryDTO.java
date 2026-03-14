package com.skillsphere.skillexchange.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ReviewHistoryDTO {
    private String reviewerName;
    private String revieweeName;
    private Integer rating;
    private String reviewComment;
    private LocalDateTime timestamp;
}
