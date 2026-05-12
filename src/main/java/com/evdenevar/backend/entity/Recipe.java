package com.evdenevar.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "recipes")
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title")
    private String title;

    @Lob // Büyük veri olduğunu belirtmek için eklendi
    @Column(name = "image_url", columnDefinition = "LONGTEXT")
    private String image;

    @Column(name = "description", columnDefinition = "TEXT")
    private String describe;

    // --- KRİTİK EKSİK BURASIYDI ---
    @ManyToOne
    @JoinColumn(name = "user_id") // Veritabanında user_id kolonuna bağlanır
    private User user;

    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonIgnore
    private List<RecipeIngredient> ingredients;

    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonIgnore
    private List<Favorite> favorites;

    // --- Getter & Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getDescribe() { return describe; }
    public void setDescribe(String describe) { this.describe = describe; }

    // User Getter & Setter
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public List<RecipeIngredient> getIngredients() { return ingredients; }
    public void setIngredients(List<RecipeIngredient> ingredients) { this.ingredients = ingredients; }

    public List<Favorite> getFavorites() { return favorites; }
    public void setFavorites(List<Favorite> favorites) { this.favorites = favorites; }
}