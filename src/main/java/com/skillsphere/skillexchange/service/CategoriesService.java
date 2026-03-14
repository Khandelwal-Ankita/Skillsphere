package com.skillsphere.skillexchange.service;

import com.skillsphere.skillexchange.Entity.Categories;
import com.skillsphere.skillexchange.dto.CategoryDTO;

import java.util.List;

public interface CategoriesService {
    Categories createCategory(Categories category);
    List<Categories> getAllCategories();
    List<CategoryDTO> getCategorySummaries();
}


