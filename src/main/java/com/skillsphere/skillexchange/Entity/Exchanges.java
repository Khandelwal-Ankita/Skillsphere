package com.skillsphere.skillexchange.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "EXCHANGES")
public class Exchanges {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EXCHANGE_ID")
    private Long exchangeId;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "REQUEST_ID", nullable = false)
    private Requests request;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "PROVIDER_ID", nullable = false)
    private Users provider;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "RECEIVER_ID", nullable = false)
    private Users receiver;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "START_DATE")
    private LocalDate startDate;

    @Column(name = "END_DATE")
    private LocalDate endDate;
}
