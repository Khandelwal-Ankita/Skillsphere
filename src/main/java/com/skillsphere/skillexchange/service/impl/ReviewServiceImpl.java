package com.skillsphere.skillexchange.service.impl;

import com.skillsphere.skillexchange.Entity.Exchanges;
import com.skillsphere.skillexchange.Entity.Reviews;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.dto.CreateReviewDTO;
import com.skillsphere.skillexchange.dto.ReviewHistoryDTO;
import com.skillsphere.skillexchange.dto.ReviewResponseDTO;
import com.skillsphere.skillexchange.repository.ReviewsRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import com.skillsphere.skillexchange.repository.ExchangesRepository;
import com.skillsphere.skillexchange.service.ReviewService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewsRepository reviewsRepository;
    private final UsersRepository usersRepository;
    private final ExchangesRepository exchangesRepository;

    public ReviewServiceImpl(ReviewsRepository reviewsRepository,
                             UsersRepository usersRepository,
                             ExchangesRepository exchangesRepository) {
        this.reviewsRepository = reviewsRepository;
        this.usersRepository = usersRepository;
        this.exchangesRepository = exchangesRepository;
    }

    @Override
    public Reviews createReview(CreateReviewDTO dto) {
        Users reviewer = usersRepository.findById(dto.getReviewerId()).orElseThrow();
        Users reviewee = usersRepository.findById(dto.getRevieweeId()).orElseThrow();
        Exchanges exchange = exchangesRepository.findById(dto.getExchangeId()).orElseThrow();

        if (reviewsRepository.existsByExchange_ExchangeIdAndReviewer_UserId(dto.getExchangeId(), dto.getReviewerId())) {
            throw new RuntimeException("Review already submitted for this exchange by this user.");
        }

        Reviews review = new Reviews();
        review.setReviewer(reviewer);
        review.setReviewee(reviewee);
        review.setExchange(exchange);
        review.setRating(dto.getRating());
        review.setReviewComment(dto.getReviewComment());
        review.setTimestamp(LocalDateTime.now());

        return reviewsRepository.save(review);
    }

    @Override
    public List<Reviews> getAllReviews() {
        return reviewsRepository.findAll();
    }

    @Override
    public List<ReviewResponseDTO> getReviewsForUser(Long userId) {
        return reviewsRepository.findAll()
                .stream()
                .filter(r -> r.getReviewee().getUserId().equals(userId))
                .map(r -> new ReviewResponseDTO(
                        r.getReviewId(),
                        r.getExchange().getExchangeId(),
                        r.getReviewer().getUserId(),
                        r.getReviewer().getFullName(),
                        r.getReviewee().getUserId(),
                        r.getReviewee().getFullName(),
                        r.getRating(),
                        r.getReviewComment(),
                        r.getTimestamp()
                ))
                .toList();
    }
    @Override
    public List<ReviewHistoryDTO> getReviewsGivenByUser(Long userId) {
        return reviewsRepository.findAll().stream()
                .filter(r -> r.getReviewer().getUserId().equals(userId))
                .map(r -> new ReviewHistoryDTO(
                        r.getReviewer().getFullName(),
                        r.getReviewee().getFullName(),
                        r.getRating(),
                        r.getReviewComment(),
                        r.getTimestamp()
                )).toList();
    }

    @Override
    public List<ReviewHistoryDTO> getReviewsReceivedByUser(Long userId) {
        return reviewsRepository.findAll().stream()
                .filter(r -> r.getReviewee().getUserId().equals(userId))
                .map(r -> new ReviewHistoryDTO(
                        r.getReviewer().getFullName(),
                        r.getReviewee().getFullName(),
                        r.getRating(),
                        r.getReviewComment(),
                        r.getTimestamp()
                )).toList();
    }

}
