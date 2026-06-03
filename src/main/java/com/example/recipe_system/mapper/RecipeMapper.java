package com.example.recipe_system.mapper;

import com.example.recipe_system.entity.Recipe;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface RecipeMapper {
    
    @Select("SELECT * FROM recipe WHERE id = #{id}")
    Recipe findById(Integer id);
    
    @Select("SELECT * FROM recipe WHERE status = 'published'")
    List<Recipe> findAllPublished();
    
    @Select("SELECT * FROM recipe")
    List<Recipe> findAll();
    
    @Insert("INSERT INTO recipe(user_id, category_id, nickname, cover_image, images, price, status, create_time) VALUES(#{userId}, #{categoryId}, #{nickname}, #{coverImage}, #{images}, #{price}, #{status}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Recipe recipe);
    
    @Update("UPDATE recipe SET nickname=#{nickname}, cover_image=#{coverImage}, images=#{images}, price=#{price}, status=#{status}, update_time=NOW() WHERE id=#{id}")
    int update(Recipe recipe);
    
    @Delete("DELETE FROM recipe WHERE id=#{id}")
    int deleteById(Integer id);
}