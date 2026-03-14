package com.skillsphere.skillexchange.dataloader;

import com.skillsphere.skillexchange.Entity.RequestSkills;
import com.skillsphere.skillexchange.Entity.Requests;
import com.skillsphere.skillexchange.Entity.Skills;
import com.skillsphere.skillexchange.repository.RequestSkillsRepository;
import com.skillsphere.skillexchange.repository.RequestsRepository;
import com.skillsphere.skillexchange.repository.SkillsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class RequestSkillsDataLoader implements CommandLineRunner {

    private final RequestSkillsRepository requestSkillsRepository;
    private final RequestsRepository requestsRepository;
    private final SkillsRepository skillsRepository;

    public RequestSkillsDataLoader(RequestSkillsRepository requestSkillsRepository, RequestsRepository requestsRepository, SkillsRepository skillsRepository) {
        this.requestSkillsRepository = requestSkillsRepository;
        this.requestsRepository = requestsRepository;
        this.skillsRepository = skillsRepository;
    }

    @Override
    public void run(String... args) {
        Requests request = requestsRepository.findById(1L).orElse(null);
        Skills skill = skillsRepository.findById(1L).orElse(null);

        if (request == null || skill == null) {
            System.out.println("⚠ Missing foreign key: request or skill not found. Skipping request-skill insert.");
            return;
        }

        RequestSkills rs = new RequestSkills();
        rs.setRequest(request);
        rs.setSkill(skill);

        requestSkillsRepository.save(rs);
        System.out.println("✅ RequestSkill inserted successfully!");
    }
}

