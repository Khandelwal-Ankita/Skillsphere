package com.skillsphere.skillexchange.service;

import com.skillsphere.skillexchange.Entity.Reviews;
import com.skillsphere.skillexchange.dto.CreateReviewDTO;
import com.skillsphere.skillexchange.dto.ReviewHistoryDTO;
import com.skillsphere.skillexchange.dto.ReviewResponseDTO;

import java.util.List;

public interface ReviewService {
    Reviews createReview(CreateReviewDTO dto);
    List<Reviews> getAllReviews();
    List<ReviewResponseDTO> getReviewsForUser(Long userId);
    List<ReviewHistoryDTO> getReviewsGivenByUser(Long userId);
    List<ReviewHistoryDTO> getReviewsReceivedByUser(Long userId);

}
