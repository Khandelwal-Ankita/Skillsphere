package com.skillsphere.skillexchange.controller;

import com.skillsphere.skillexchange.dto.RequestSkillsDTO;
import com.skillsphere.skillexchange.Entity.RequestSkills;
import com.skillsphere.skillexchange.service.RequestSkillsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/request-skills")
public class RequestSkillsController {

    private final RequestSkillsService service;

    public RequestSkillsController(RequestSkillsService service) {
        this.service = service;
    }

    @PostMapping
    public RequestSkills addSkill(@RequestBody RequestSkillsDTO dto) {
        return service.addSkillToRequest(dto);
    }

    @GetMapping("/{requestId}")
    public List<RequestSkills> getSkills(@PathVariable Long requestId) {
        return service.getSkillsByRequest(requestId);
    }

    @DeleteMapping("/{requestId}/{skillId}")
    public String deleteSkill(@PathVariable Long requestId, @PathVariable Long skillId) {
        service.removeSkillFromRequest(requestId, skillId);
        return "Skill removed from request";
    }
}
