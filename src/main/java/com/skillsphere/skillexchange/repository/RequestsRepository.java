package com.skillsphere.skillexchange.repository;

import com.skillsphere.skillexchange.Entity.Requests;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequestsRepository extends JpaRepository<Requests, Long> {
    List<Requests> findByRequesterUserId(Long userId);

}
