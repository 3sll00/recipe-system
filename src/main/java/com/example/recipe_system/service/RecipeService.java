package com.example.recipe_system.service;

import com.example.recipe_system.entity.Recipe;
import com.example.recipe_system.mapper.RecipeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RecipeService {
    
    @Autowired
    private RecipeMapper recipeMapper;
    
    public Recipe getRecipeById(Integer id) {
        return recipeMapper.findById(id);
    }
    
    public List<Recipe> getAllPublishedRecipes() {
        return recipeMapper.findAllPublished();
    }
    
    public List<Recipe> getAllRecipes() {
        return recipeMapper.findAll();
    }
    
    public int addRecipe(Recipe recipe) {
        return recipeMapper.insert(recipe);
    }
    
    public int updateRecipe(Recipe recipe) {
        return recipeMapper.update(recipe);
    }
    
    public int deleteRecipe(Integer id) {
        return recipeMapper.deleteById(id);
    }
}