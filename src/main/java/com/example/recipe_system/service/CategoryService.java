package com.example.recipe_system.service;

import com.example.recipe_system.entity.Category;
import com.example.recipe_system.mapper.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryMapper categoryMapper;
    
    // 查询
    public Category getCategoryById(Integer id) {
        return categoryMapper.findById(id);
    }
    
    public List<Category> getAllCategories() {
        return categoryMapper.findAll();
    }
    
    // 新增
    public int addCategory(Category category) {
        return categoryMapper.insert(category);
    }
    
    // 修改
    public int updateCategory(Category category) {
        return categoryMapper.update(category);
    }
    
    // 删除
    public int deleteCategory(Integer id) {
        return categoryMapper.deleteById(id);
    }
}