package com.evdenevar.backend.repository;

import com.evdenevar.backend.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findByIngredientsIn(List<String> ingredients);
    List<Recipe> findByTitleContainingIgnoreCase(String title);
    List<Recipe> findByUserId(Long userId);
}
