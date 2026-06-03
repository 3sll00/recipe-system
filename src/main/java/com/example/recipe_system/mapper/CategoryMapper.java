package com.example.recipe_system.mapper;

import com.example.recipe_system.entity.Category;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CategoryMapper {
    
    // 查询
    @Select("SELECT * FROM category WHERE id = #{id}")
    Category findById(Integer id);
    
    @Select("SELECT * FROM category ORDER BY sort_order ASC")
    List<Category> findAll();
    
    // 新增
    @Insert("INSERT INTO category(name, sort_order, create_time) VALUES(#{name}, #{sortOrder}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Category category);
    
    // 修改
    @Update("UPDATE category SET name=#{name}, sort_order=#{sortOrder} WHERE id=#{id}")
    int update(Category category);
    
    // 删除
    @Delete("DELETE FROM category WHERE id=#{id}")
    int deleteById(Integer id);
}