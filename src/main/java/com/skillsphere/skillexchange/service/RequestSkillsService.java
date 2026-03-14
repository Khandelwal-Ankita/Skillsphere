package com.skillsphere.skillexchange.service;

import com.skillsphere.skillexchange.dto.RequestSkillsDTO;
import com.skillsphere.skillexchange.Entity.RequestSkills;

import java.util.List;

public interface RequestSkillsService {

    RequestSkills addSkillToRequest(RequestSkillsDTO dto);

    List<RequestSkills> getSkillsByRequest(Long requestId);

    void removeSkillFromRequest(Long requestId, Long skillId);
}

