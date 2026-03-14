package com.skillsphere.skillexchange.controller;

import com.skillsphere.skillexchange.Entity.Categories;
import com.skillsphere.skillexchange.dto.CategoryDTO;
import com.skillsphere.skillexchange.service.CategoriesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories") //
public class CategoriesController {

    private final CategoriesService categoriesService;

    public CategoriesController(CategoriesService categoriesService) {
        this.categoriesService = categoriesService;
    }

    @PostMapping("/add")
    public Categories addCategory(@RequestBody Categories category) {
        return categoriesService.createCategory(category);
    }

    @GetMapping("/all")
    public List<Categories> getAllCategories() {
        return categoriesService.getAllCategories();
    }

    @GetMapping("/summary")
    public List<CategoryDTO> getCategorySummaries() {
        return categoriesService.getCategorySummaries();
    }
}
