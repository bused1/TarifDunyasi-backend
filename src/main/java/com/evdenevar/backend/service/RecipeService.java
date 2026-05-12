package com.evdenevar.backend.service;

import com.evdenevar.backend.entity.Recipe;
import com.evdenevar.backend.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecipeService {
    @Autowired
    private RecipeRepository recipeRepository;

    // 1. DÜZELTME: Repository'deki yeni isimle uyumlu hale getirdik
    public List<Recipe> getRecipesByUserId(Long userId) {
        return recipeRepository.findByUserId(userId);
    }

    // 2. EKSİK: Controller'da çağırdığın addRecipe metodunu buraya eklemelisin
    public Recipe addRecipe(Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    public List<Recipe> findByIngredients(List<String> ingredients) {
        return recipeRepository.findByIngredientsIn(ingredients);
    }

    public List<Recipe> searchRecipesByTitle(String query) {
        if (query == null || query.trim().isEmpty()) {
            return recipeRepository.findAll();
        }
        return recipeRepository.findByTitleContainingIgnoreCase(query);
    }

    public Recipe updateRecipe(Long id, Recipe updatedRecipe) {
        return recipeRepository.findById(id).map(recipe -> {
            recipe.setTitle(updatedRecipe.getTitle());
            recipe.setImage(updatedRecipe.getImage());
            recipe.setDescribe(updatedRecipe.getDescribe());
            // User nesnesini koruyoruz; eğer yeni tarif eklenmiyorsa mevcut ilişki devam eder
            return recipeRepository.save(recipe);
        }).orElse(null);
    }

    public void deleteRecipe(Long id) {
        recipeRepository.deleteById(id);
    }

    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }
}