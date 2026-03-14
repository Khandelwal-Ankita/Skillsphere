package com.skillsphere.skillexchange.service.impl;

import com.skillsphere.skillexchange.Entity.*;
import com.skillsphere.skillexchange.dto.RequestSkillsDTO;
import com.skillsphere.skillexchange.repository.*;
import com.skillsphere.skillexchange.service.RequestSkillsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestSkillsServiceImpl implements RequestSkillsService {

    private final RequestSkillsRepository requestSkillsRepo;
    private final RequestsRepository requestsRepo;
    private final SkillsRepository skillsRepo;

    public RequestSkillsServiceImpl(RequestSkillsRepository requestSkillsRepo,
                                    RequestsRepository requestsRepo,
                                    SkillsRepository skillsRepo) {
        this.requestSkillsRepo = requestSkillsRepo;
        this.requestsRepo = requestsRepo;
        this.skillsRepo = skillsRepo;
    }

    @Override
    public RequestSkills addSkillToRequest(RequestSkillsDTO dto) {

        Requests request = requestsRepo.findById(dto.getRequestId())
                .orElseThrow(() -> new RuntimeException("Request not found"));

        Skills skill = skillsRepo.findById(dto.getSkillId())
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        RequestSkillsId id = new RequestSkillsId(dto.getRequestId(), dto.getSkillId());

        RequestSkills rs = new RequestSkills();
        rs.setId(id);
        rs.setRequest(request);
        rs.setSkill(skill);

        return requestSkillsRepo.save(rs);
    }

    @Override
    public List<RequestSkills> getSkillsByRequest(Long requestId) {
        return requestSkillsRepo.findAll()
                .stream()
                .filter(rs -> rs.getId().getRequestId().equals(requestId))
                .toList();
    }

    @Override
    public void removeSkillFromRequest(Long requestId, Long skillId) {
        RequestSkillsId id = new RequestSkillsId(requestId, skillId);
        requestSkillsRepo.deleteById(id);
    }
}

