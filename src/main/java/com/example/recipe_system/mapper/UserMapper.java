package com.example.recipe_system.mapper;

import com.example.recipe_system.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface UserMapper {
    
    // 查询
    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Integer id);
    
    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);
    
    @Select("SELECT * FROM user")
    List<User> findAll();
    
    // 新增
    @Insert("INSERT INTO user(username, password, nickname, create_time) VALUES(#{username}, #{password}, #{nickname}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
    
    // 修改
    @Update("UPDATE user SET username=#{username}, nickname=#{nickname}, update_time=NOW() WHERE id=#{id}")
    int update(User user);
    
    // 删除
    @Delete("DELETE FROM user WHERE id=#{id}")
    int deleteById(Integer id);
}