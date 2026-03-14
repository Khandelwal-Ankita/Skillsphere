package com.skillsphere.skillexchange.repository;

import com.skillsphere.skillexchange.Entity.Categories;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriesRepository extends JpaRepository<Categories, Long> {
    Categories findByCategoryName(String categoryName);
    boolean existsByCategoryName(String categoryName);
}
