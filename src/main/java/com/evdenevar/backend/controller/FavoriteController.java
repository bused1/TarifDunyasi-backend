package com.evdenevar.backend.controller;

import com.evdenevar.backend.entity.Favorite;
import com.evdenevar.backend.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorites")
@CrossOrigin(origins = "*")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @GetMapping("/user/{userId}")
    public List<Favorite> getFavoritesByUserId(@PathVariable Long userId) {
        return favoriteService.getFavoritesByUserId(userId);
    }

    @PostMapping("/toggle")
    public ResponseEntity<String> toggleFavorite(@RequestParam Long userId, @RequestParam Long recipeId) {
        // Bu logu ekleyerek isteğin gelip gelmediğini konsoldan görebiliriz
        System.out.println("Silme isteği geldi: User " + userId + " Recipe " + recipeId);
        String result = favoriteService.toggleFavorite(userId, recipeId);
        return ResponseEntity.ok(result);
    }
}