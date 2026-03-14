package com.skillsphere.skillexchange.controller;

import com.skillsphere.skillexchange.Entity.Requests;
import com.skillsphere.skillexchange.dto.CreateRequestDTO;
import com.skillsphere.skillexchange.dto.RequestsDTO;
import com.skillsphere.skillexchange.service.RequestsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/requests")
public class RequestsController {

    private final RequestsService requestsService;

    public RequestsController(RequestsService requestsService) {
        this.requestsService = requestsService;
    }

    @PostMapping
    public Requests createRequest(@RequestBody CreateRequestDTO dto) {
        System.out.println("Creating request for user: " + dto.getRequesterId());
        System.out.println("Skill IDs: " + dto.getSkillIds());
        return requestsService.createRequest(dto);
    }

    @GetMapping
    public List<Requests> getAllRequests() {
        return requestsService.getAllRequests();
    }

    @GetMapping("/user/{userId}")
    public List<RequestsDTO> getRequestsByUser(@PathVariable Long userId) {
        List<Requests> requests = requestsService.getRequestsByUser(userId);

        return requests.stream().map(r -> {
            List<String> skillNames = r.getRequestSkills().stream()
                    .map(rs -> rs.getSkill().getSkillName())
                    .collect(Collectors.toList());

            System.out.println("Request ID: " + r.getRequestId() + " | Skills: " + skillNames);

            return new RequestsDTO(
                    r.getRequestId(),
                    r.getTitle(),
                    r.getDescription(),
                    skillNames
            );
        }).collect(Collectors.toList());
    }
}
