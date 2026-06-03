package com.example.recipe_system.controller;

import com.example.recipe_system.entity.Recipe;
import com.example.recipe_system.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/recipe")
public class RecipeController {
    
    @Autowired
    private RecipeService recipeService;
    
    @GetMapping("/{id}")
    public Recipe getRecipeById(@PathVariable Integer id) {
        return recipeService.getRecipeById(id);
    }
    
    @GetMapping("/list")
    public Map<String, Object> getRecipes(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword) {
        
        System.out.println("=== 分页请求 ===");
        System.out.println("page: " + page + ", pageSize: " + pageSize + ", keyword: " + keyword);
        
        // 获取所有数据
        List<Recipe> allRecipes = recipeService.getAllRecipes();
        System.out.println("总数据量: " + allRecipes.size());
        
        // 搜索过滤
        if (keyword != null && !keyword.isEmpty()) {
            allRecipes = allRecipes.stream()
                    .filter(r -> r.getNickname() != null && r.getNickname().contains(keyword))
                    .collect(Collectors.toList());
        }
        
        // 计算总数
        int total = allRecipes.size();
        
        // 计算分页
        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, total);
        
        System.out.println("start: " + start + ", end: " + end);
        
        List<Recipe> list = allRecipes.subList(start, end);
        
        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);
        
        System.out.println("返回数据量: " + list.size());
        
        return result;
    }
    
    @GetMapping("/published")
    public List<Recipe> getPublishedRecipes() {
        return recipeService.getAllPublishedRecipes();
    }
    
    @PostMapping("/add")
    public String addRecipe(@RequestBody Recipe recipe) {
        int result = recipeService.addRecipe(recipe);
        return result > 0 ? "添加成功" : "添加失败";
    }
    
    @PutMapping("/update")
    public String updateRecipe(@RequestBody Recipe recipe) {
        int result = recipeService.updateRecipe(recipe);
        return result > 0 ? "修改成功" : "修改失败";
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteRecipe(@PathVariable Integer id) {
        int result = recipeService.deleteRecipe(id);
        return result > 0 ? "删除成功" : "删除失败";
    }
}