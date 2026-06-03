package com.example.recipe_system.mapper;

import com.example.recipe_system.entity.Favorite;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface FavoriteMapper {
    
    // 查询
    @Select("SELECT * FROM favorite WHERE id = #{id}")
    Favorite findById(Integer id);
    
    @Select("SELECT * FROM favorite WHERE user_id = #{userId}")
    List<Favorite> findByUserId(Integer userId);
    
    @Select("SELECT * FROM favorite WHERE user_id = #{userId} AND recipe_id = #{recipeId}")
    Favorite findByUserAndRecipe(Integer userId, Integer recipeId);
    
    @Select("SELECT * FROM favorite")
    List<Favorite> findAll();
    
    // 新增
    @Insert("INSERT INTO favorite(user_id, recipe_id, create_time) VALUES(#{userId}, #{recipeId}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Favorite favorite);
    
    // 删除
    @Delete("DELETE FROM favorite WHERE id=#{id}")
    int deleteById(Integer id);
    
    @Delete("DELETE FROM favorite WHERE user_id=#{userId} AND recipe_id=#{recipeId}")
    int deleteByUserAndRecipe(Integer userId, Integer recipeId);
}