package com.example.recipe_system.controller;

import com.example.recipe_system.entity.Category;
import com.example.recipe_system.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;
    
    // 查询
    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable Integer id) {
        return categoryService.getCategoryById(id);
    }
    
    @GetMapping("/list")
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }
    
    // 新增
    @PostMapping("/add")
    public String addCategory(@RequestBody Category category) {
        int result = categoryService.addCategory(category);
        return result > 0 ? "添加成功" : "添加失败";
    }
    
    // 修改
    @PutMapping("/update")
    public String updateCategory(@RequestBody Category category) {
        int result = categoryService.updateCategory(category);
        return result > 0 ? "修改成功" : "修改失败";
    }
    
    // 删除
    @DeleteMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Integer id) {
        int result = categoryService.deleteCategory(id);
        return result > 0 ? "删除成功" : "删除失败";
    }
}