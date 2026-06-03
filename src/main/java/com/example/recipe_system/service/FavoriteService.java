package com.example.recipe_system.service;

import com.example.recipe_system.entity.Favorite;
import com.example.recipe_system.mapper.FavoriteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FavoriteService {
    
    @Autowired
    private FavoriteMapper favoriteMapper;
    
    // 查询
    public Favorite getFavoriteById(Integer id) {
        return favoriteMapper.findById(id);
    }
    
    public List<Favorite> getFavoritesByUserId(Integer userId) {
        return favoriteMapper.findByUserId(userId);
    }
    
    public Favorite getFavoriteByUserAndRecipe(Integer userId, Integer recipeId) {
        return favoriteMapper.findByUserAndRecipe(userId, recipeId);
    }
    
    public List<Favorite> getAllFavorites() {
        return favoriteMapper.findAll();
    }
    
    // 新增
    public int addFavorite(Favorite favorite) {
        return favoriteMapper.insert(favorite);
    }
    
    // 删除
    public int deleteFavorite(Integer id) {
        return favoriteMapper.deleteById(id);
    }
    
    public int deleteFavoriteByUserAndRecipe(Integer userId, Integer recipeId) {
        return favoriteMapper.deleteByUserAndRecipe(userId, recipeId);
    }
}