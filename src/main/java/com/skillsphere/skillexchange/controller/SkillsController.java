package com.skillsphere.skillexchange.controller;

import com.skillsphere.skillexchange.dto.SkillsDTO;
import com.skillsphere.skillexchange.service.SkillsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class SkillsController {

    private final SkillsService skillsService;

    public SkillsController(SkillsService skillsService) {
        this.skillsService = skillsService;
    }

    @GetMapping
    public List<SkillsDTO> getAllSkills() {
        return skillsService.getAllSkills();
    }
}
