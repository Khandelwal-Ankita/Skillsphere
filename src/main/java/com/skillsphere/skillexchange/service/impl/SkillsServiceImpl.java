package com.skillsphere.skillexchange.service.impl;

import com.skillsphere.skillexchange.Entity.Categories;
import com.skillsphere.skillexchange.Entity.Skills;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.dto.SkillsDTO;
import com.skillsphere.skillexchange.repository.CategoriesRepository;
import com.skillsphere.skillexchange.repository.SkillsRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import com.skillsphere.skillexchange.service.SkillsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SkillsServiceImpl implements SkillsService {

    private final SkillsRepository skillsRepo;
    private final UsersRepository usersRepo;
    private final CategoriesRepository categoriesRepo;

    public SkillsServiceImpl(SkillsRepository skillsRepo, UsersRepository usersRepo, CategoriesRepository categoriesRepo) {
        this.skillsRepo = skillsRepo;
        this.usersRepo = usersRepo;
        this.categoriesRepo = categoriesRepo;
    }

    @Override
    public Skills addSkill(Long userId, Long categoryId, Skills skill) {
        Users user = usersRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Categories category = categoriesRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        skill.setUser(user);
        skill.setCategory(category);

        return skillsRepo.save(skill);
    }

    @Override
    public List<Skills> getSkillsByUser(Long userId) {
        return skillsRepo.findByUserUserId(userId);
    }

    @Override
    public List<Skills> getSkillsByCategory(Long categoryId) {
        return skillsRepo.findByCategoryCategoryId(categoryId);
    }

    @Override
    public List<SkillsDTO> getAllSkills() {
        return skillsRepo.findAll().stream()
                .map(s -> new SkillsDTO(
                        s.getSkillId(),
                        s.getSkillName(),
                        s.getDescription(),
                        s.getCategory().getCategoryName(),
                        s.getUser().getUserId(),
                        s.getUser().getName()
                ))
                .collect(Collectors.toList());
    }
}
