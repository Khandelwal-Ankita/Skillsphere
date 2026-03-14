package com.skillsphere.skillexchange.repository;

import com.skillsphere.skillexchange.Entity.RequestSkills;
import com.skillsphere.skillexchange.Entity.RequestSkillsId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestSkillsRepository extends JpaRepository<RequestSkills, RequestSkillsId> {
}

