package com.skillsphere.skillexchange.service.impl;

import com.skillsphere.skillexchange.Entity.Categories;
import com.skillsphere.skillexchange.dto.CategoryDTO;
import com.skillsphere.skillexchange.repository.CategoriesRepository;
import com.skillsphere.skillexchange.service.CategoriesService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriesServiceImpl implements CategoriesService {

    private final CategoriesRepository categoriesRepository;

    public CategoriesServiceImpl(CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    @Override
    public Categories createCategory(Categories category) {
        if (categoriesRepository.existsByCategoryName(category.getCategoryName())) {
            throw new RuntimeException("Category already exists");
        }
        return categoriesRepository.save(category);
    }

    @Override
    public List<Categories> getAllCategories() {
        return categoriesRepository.findAll();
    }
    @Override
    public List<CategoryDTO> getCategorySummaries() {
        return categoriesRepository.findAll().stream()
                .map(c -> new CategoryDTO(c.getCategoryId(), c.getCategoryName()))
                .collect(Collectors.toList());
    }

}

