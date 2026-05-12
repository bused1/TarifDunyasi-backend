package com.evdenevar.backend.controller;

import com.evdenevar.backend.entity.Recipe;
import com.evdenevar.backend.repository.RecipeRepository;
import com.evdenevar.backend.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/recipes")
@CrossOrigin(origins = "*") // Bunu mutlaka ekle, mobilde hata almaman için şart!
public class RecipeController {

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private RecipeService recipeService;

    // BURAYI GÜNCELLE: Parantez içine "/all" ekledik
    @GetMapping("/all")
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    @GetMapping("/search")
    public List<Recipe> searchRecipes(@RequestParam("query") String query) { // Buradaki "query" ismi önemli
        return recipeService.searchRecipesByTitle(query);
    }
    @GetMapping("/user/{userId}")
    public List<Recipe> getRecipesByUserId(@PathVariable Long userId) {
        return recipeService.getRecipesByUserId(userId);
    }
    @PostMapping("/add")
    public ResponseEntity<Recipe> addRecipe(@RequestBody Recipe recipe) {
        try {
            Recipe savedRecipe = recipeRepository.save(recipe);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedRecipe);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Recipe> updateRecipe(@PathVariable Long id, @RequestBody Recipe recipe) {
        Recipe updated = recipeService.updateRecipe(id, recipe);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteRecipe(@PathVariable Long id) {
        recipeService.deleteRecipe(id);
        return ResponseEntity.noContent().build();
    }
}