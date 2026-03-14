package com.skillsphere.skillexchange.dataloader;

import com.skillsphere.skillexchange.Entity.Skills;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.Entity.Categories;
import com.skillsphere.skillexchange.repository.SkillsRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import com.skillsphere.skillexchange.repository.CategoriesRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class SkillsDataLoader implements CommandLineRunner {

    private final SkillsRepository skillsRepository;
    private final UsersRepository usersRepository;
    private final CategoriesRepository categoriesRepository;

    public SkillsDataLoader(SkillsRepository skillsRepository, UsersRepository usersRepository, CategoriesRepository categoriesRepository) {
        this.skillsRepository = skillsRepository;
        this.usersRepository = usersRepository;
        this.categoriesRepository = categoriesRepository;
    }

    @Override
    public void run(String... args) {
        Users user = usersRepository.findById(1L).orElse(null);
        Categories category = categoriesRepository.findById(1L).orElse(null);

        if (user == null || category == null) {
            System.out.println("⚠ Missing foreign key: user or category not found. Skipping skill insert.");
            return;
        }

        Skills skill = new Skills();
        skill.setUser(user);
        skill.setCategory(category);
        skill.setSkillName("Java Development");
        skill.setDescription("Full-stack Java and Spring Boot experience.");

        skillsRepository.save(skill);
        System.out.println("✅ Skill inserted successfully!");
    }
}

