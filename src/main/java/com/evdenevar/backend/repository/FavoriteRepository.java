package com.evdenevar.backend.repository;

import com.evdenevar.backend.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    // Service içindeki isimlendirmeyle birebir aynı olmalı:
    List<Favorite> findByUser_Id(Long userId);
    boolean existsByUserIdAndRecipeId(Long userId, Long recipeId);

    // Silmek için özel bir sorgu
    void deleteByUserIdAndRecipeId(Long userId, Long recipeId);
    // Toggle için gereken arama metodu:
    Optional<Favorite> findByUserIdAndRecipeId(Long userId, Long recipeId);
}