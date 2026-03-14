package com.skillsphere.skillexchange.dataloader;

import com.skillsphere.skillexchange.Entity.Exchanges;
import com.skillsphere.skillexchange.Entity.Reviews;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.repository.ReviewsRepository;
import com.skillsphere.skillexchange.repository.ExchangesRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class ReviewsDataLoader implements CommandLineRunner {

    private final ReviewsRepository reviewsRepository;
    private final ExchangesRepository exchangesRepository;
    private final UsersRepository usersRepository;

    public ReviewsDataLoader(ReviewsRepository reviewsRepository,
                             ExchangesRepository exchangesRepository,
                             UsersRepository usersRepository) {
        this.reviewsRepository = reviewsRepository;
        this.exchangesRepository = exchangesRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public void run(String... args) {

        Exchanges exchange = exchangesRepository.findById(1L).orElse(null);
        Users reviewer = usersRepository.findById(1L).orElse(null);
        Users reviewee = usersRepository.findById(2L).orElse(null);

        if (exchange == null || reviewer == null || reviewee == null) {
            System.out.println("⚠ Missing foreign key: exchange/user not found. Skipping review insert.");
            return;
        }

        // ✅ Check to prevent duplicate insert
        if (reviewsRepository.existsByExchange_ExchangeIdAndReviewer_UserId(exchange.getExchangeId(), reviewer.getUserId())) {
            System.out.println("⚠ Review already exists for this exchange and reviewer. Skipping insert.");
            return;
        }

        Reviews review = new Reviews();
        review.setExchange(exchange);
        review.setReviewer(reviewer);
        review.setReviewee(reviewee);
        review.setRating(5);
        review.setReviewComment("Excellent skill exchange! Very professional.");

        reviewsRepository.save(review);
        System.out.println("✅ Review inserted successfully!");
    }
}
