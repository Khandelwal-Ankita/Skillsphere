package com.skillsphere.skillexchange.service.impl;

import com.skillsphere.skillexchange.Entity.RequestStatus;
import com.skillsphere.skillexchange.Entity.Requests;
import com.skillsphere.skillexchange.Entity.RequestSkills;
import com.skillsphere.skillexchange.Entity.Skills;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.dto.CreateRequestDTO;
import com.skillsphere.skillexchange.repository.RequestsRepository;
import com.skillsphere.skillexchange.repository.SkillsRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import com.skillsphere.skillexchange.service.RequestsService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RequestsServiceImpl implements RequestsService {

    private final RequestsRepository requestsRepository;
    private final UsersRepository usersRepository;
    private final SkillsRepository skillsRepository;

    public RequestsServiceImpl(RequestsRepository requestsRepository,
                               UsersRepository usersRepository,
                               SkillsRepository skillsRepository) {
        this.requestsRepository = requestsRepository;
        this.usersRepository = usersRepository;
        this.skillsRepository = skillsRepository;
    }

    @Override
    public Requests createRequest(CreateRequestDTO dto) {
        Users requester = usersRepository.findById(dto.getRequesterId())
                .orElseThrow(() -> new RuntimeException("Requester not found"));

        Requests request = new Requests();
        request.setRequester(requester);
        request.setTitle(dto.getTitle());
        request.setDescription(dto.getDescription());
        request.setStatus(RequestStatus.PENDING);
        request.setCreatedTs(LocalDateTime.now());

        // Save request first to get ID
        Requests savedRequest = requestsRepository.save(request);

        // Link skills to request
        List<Skills> skills = skillsRepository.findAllById(dto.getSkillIds());
        List<RequestSkills> requestSkills = skills.stream()
                .map(skill -> new RequestSkills(savedRequest, skill))
                .collect(Collectors.toList());

        savedRequest.setRequestSkills(requestSkills);
        return requestsRepository.save(savedRequest); // Save again with skills
    }

    @Override
    public List<Requests> getRequestsByUser(Long userId) {
        return requestsRepository.findByRequesterUserId(userId);
    }

    @Override
    public List<Requests> getAllRequests() {
        return requestsRepository.findAll();
    }
}
