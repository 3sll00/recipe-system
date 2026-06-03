package com.example.recipe_system.controller;

import com.example.recipe_system.entity.Favorite;
import com.example.recipe_system.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/favorite")
public class FavoriteController {
    
    @Autowired
    private FavoriteService favoriteService;
    
    // 查询
    @GetMapping("/{id}")
    public Favorite getFavoriteById(@PathVariable Integer id) {
        return favoriteService.getFavoriteById(id);
    }
    
    @GetMapping("/user/{userId}")
    public List<Favorite> getFavoritesByUserId(@PathVariable Integer userId) {
        return favoriteService.getFavoritesByUserId(userId);
    }
    
    @GetMapping("/check")
    public Favorite checkFavorite(@RequestParam Integer userId, @RequestParam Integer recipeId) {
        return favoriteService.getFavoriteByUserAndRecipe(userId, recipeId);
    }
    
    @GetMapping("/list")
    public List<Favorite> getAllFavorites() {
        return favoriteService.getAllFavorites();
    }
    
    // 新增
    @PostMapping("/add")
    public String addFavorite(@RequestBody Favorite favorite) {
        int result = favoriteService.addFavorite(favorite);
        return result > 0 ? "收藏成功" : "收藏失败";
    }
    
    // 删除
    @DeleteMapping("/delete/{id}")
    public String deleteFavorite(@PathVariable Integer id) {
        int result = favoriteService.deleteFavorite(id);
        return result > 0 ? "取消收藏成功" : "取消收藏失败";
    }
    
    @DeleteMapping("/delete")
    public String deleteFavoriteByUserAndRecipe(@RequestParam Integer userId, @RequestParam Integer recipeId) {
        int result = favoriteService.deleteFavoriteByUserAndRecipe(userId, recipeId);
        return result > 0 ? "取消收藏成功" : "取消收藏失败";
    }
}