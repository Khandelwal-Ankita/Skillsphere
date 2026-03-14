package com.skillsphere.skillexchange.dataloader;

import com.skillsphere.skillexchange.Entity.Categories;
import com.skillsphere.skillexchange.repository.CategoriesRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class CategoriesDataLoader implements CommandLineRunner {

    private final CategoriesRepository categoriesRepository;

    public CategoriesDataLoader(CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    @Override
    public void run(String... args) {
        // Define the name of the category to insert
        final String categoryName = "Programming";

        // 1. Check if the category already exists in the database
        if (categoriesRepository.findByCategoryName(categoryName) == null) {

            // 2. If it doesn't exist, create and save the new category
            Categories category = new Categories();
            category.setCategoryName(categoryName);
            category.setDescription("Covers languages like Java, Python, and C++.");

            categoriesRepository.save(category);
            System.out.println("✅ Initial Category inserted: " + categoryName);

        } else {
            System.out.println("ℹ️ Initial Category already exists: " + categoryName + ". Skipping insertion.");
        }
    }
}