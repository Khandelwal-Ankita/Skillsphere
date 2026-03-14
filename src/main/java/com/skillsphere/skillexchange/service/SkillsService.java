package com.skillsphere.skillexchange.service;

import com.skillsphere.skillexchange.Entity.Skills;
import com.skillsphere.skillexchange.dto.SkillsDTO;

import java.util.List;

public interface SkillsService {
    Skills addSkill(Long userId, Long categoryId, Skills skill);
    List<Skills> getSkillsByUser(Long userId);
    List<Skills> getSkillsByCategory(Long categoryId);
    List<SkillsDTO> getAllSkills();
}


