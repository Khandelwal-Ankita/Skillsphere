package com.skillsphere.skillexchange.controller;

import com.skillsphere.skillexchange.Entity.Reviews;
import com.skillsphere.skillexchange.dto.CreateReviewDTO;
import com.skillsphere.skillexchange.dto.ReviewHistoryDTO;
import com.skillsphere.skillexchange.dto.ReviewResponseDTO;
import com.skillsphere.skillexchange.service.ReviewService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewsController {

    private final ReviewService reviewService;

    public ReviewsController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public Reviews createReview(@RequestBody CreateReviewDTO dto) {
        return reviewService.createReview(dto);
    }

    @GetMapping
    public List<Reviews> getAll() {
        return reviewService.getAllReviews();
    }

    @GetMapping("/user/{userId}")
    public List<ReviewResponseDTO> getReviewsForUser(@PathVariable Long userId) {
        return reviewService.getReviewsForUser(userId);
    }
    @GetMapping("/given/{userId}")
    public List<ReviewHistoryDTO> getGivenReviews(@PathVariable Long userId) {
        return reviewService.getReviewsGivenByUser(userId);
    }

    @GetMapping("/received/{userId}")
    public List<ReviewHistoryDTO> getReceivedReviews(@PathVariable Long userId) {
        return reviewService.getReviewsReceivedByUser(userId);
    }

}
