package com.skillsphere.skillexchange.Entity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "USERS")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "USER_ID")
    private Long userId;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "EMAIL", nullable = false, unique = true)
    private String email;

    @Column(name = "PASSWORD_HASH", nullable = false)
    private String passwordHash;

    @Column(name = "PHONE")
    private String phone;

    @Column(name = "ADDRESS")
    private String address;

    @Column(name = "REGISTRATION_TS")
    private LocalDateTime registrationTs;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Skills> skills;

    @OneToMany(mappedBy = "requester")
    @JsonIgnore
    private List<Requests> requests;

    @OneToMany(mappedBy = "provider")
    @JsonIgnore
    private List<Exchanges> providedExchanges;

    @OneToMany(mappedBy = "receiver")
    @JsonIgnore
    private List<Exchanges> receivedExchanges;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<CreditTransactions> creditTransactions;

    @OneToMany(mappedBy = "reviewer")
    @JsonIgnore
    private List<Reviews> givenReviews;

    @OneToMany(mappedBy = "reviewee")
    @JsonIgnore
    private List<Reviews> receivedReviews;
    public String getFullName() {
        return this.name;
    }

}

