package com.evdenevar.backend.service;

import com.evdenevar.backend.entity.Ingredient;
import com.evdenevar.backend.repository.IngredientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IngredientService {

    @Autowired
    private IngredientRepository ingredientRepository;

    // Tüm malzemeleri getir
    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    }

    // ID ile malzeme getir
    public Ingredient getIngredientById(Long id) {
        Optional<Ingredient> ingredient = ingredientRepository.findById(id);
        return ingredient.orElse(null);
    }

    // Yeni malzeme ekle
    public Ingredient saveIngredient(Ingredient ingredient) {
        return ingredientRepository.save(ingredient);
    }

    // Malzemeyi güncelle
    public Ingredient updateIngredient(Long id, Ingredient ingredientDetails) {
        Optional<Ingredient> optionalIngredient = ingredientRepository.findById(id);
        if (optionalIngredient.isPresent()) {
            Ingredient ingredient = optionalIngredient.get();
            ingredient.setName(ingredientDetails.getName());
            return ingredientRepository.save(ingredient);
        }
        return null;
    }

    // Malzemeyi sil
    public boolean deleteIngredient(Long id) {
        Optional<Ingredient> optionalIngredient = ingredientRepository.findById(id);
        if (optionalIngredient.isPresent()) {
            ingredientRepository.deleteById(id);
            return true;
        }
        return false;
    }
}