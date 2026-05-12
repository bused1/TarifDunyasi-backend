package com.evdenevar.backend.service;

import com.evdenevar.backend.entity.Favorite;
import com.evdenevar.backend.entity.Recipe;
import com.evdenevar.backend.entity.User;
import com.evdenevar.backend.repository.FavoriteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;

    public List<Favorite> getFavoritesByUserId(Long userId) {
        return favoriteRepository.findByUser_Id(userId);
    }

    public Favorite addFavorite(Favorite favorite) {
        return favoriteRepository.save(favorite);
    }
    @Transactional
    public String toggleFavorite(Long userId, Long recipeId) {
        // 1. Önce bu kullanıcı bu tarifi daha önce eklemiş mi kontrol et
        Optional<Favorite> existingFavorite = favoriteRepository.findByUserIdAndRecipeId(userId, recipeId);

        if (existingFavorite.isPresent()) {
            // 2. Varsa sil (Favoriden Çıkar)
            favoriteRepository.delete(existingFavorite.get());
            return "Favoriden kaldırıldı";
        } else {
            // 3. Yoksa yeni kayıt oluştur (Favoriye Ekle)
            Favorite favorite = new Favorite();

            User user = new User();
            user.setId(userId);
            favorite.setUser(user);

            Recipe recipe = new Recipe();
            recipe.setId(recipeId);
            favorite.setRecipe(recipe);

            favoriteRepository.save(favorite);
            return "Favorilere eklendi";
        }
    }
}