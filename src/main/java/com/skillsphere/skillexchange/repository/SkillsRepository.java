package com.skillsphere.skillexchange.repository;

import com.skillsphere.skillexchange.Entity.Skills;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillsRepository extends JpaRepository<Skills, Long> {
    List<Skills> findByUserUserId(Long userId);
    List<Skills> findByCategoryCategoryId(Long categoryId);
}


