package com.skillsphere.skillexchange.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "REVIEWS",
        uniqueConstraints = @UniqueConstraint(
                name = "UK_EXCHANGE_REVIEWER",
                columnNames = {"EXCHANGE_ID", "REVIEWER_ID"}
        )
)
public class Reviews {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "REVIEW_ID")
    private Long reviewId;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "EXCHANGE_ID", nullable = false)
    private Exchanges exchange;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "REVIEWER_ID", nullable = false)
    private Users reviewer;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "REVIEWEE_ID", nullable = false)
    private Users reviewee;

    @Column(name = "RATING", nullable = false)
    private Integer rating;

    @Column(name = "REVIEW_COMMENT")
    private String reviewComment;

    @Column(name = "TIMESTAMP", nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();
}
