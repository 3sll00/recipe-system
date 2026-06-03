package com.example.recipe_system.service;

import com.example.recipe_system.entity.User;
import com.example.recipe_system.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    // 查询
    public User getUserById(Integer id) {
        return userMapper.findById(id);
    }
    
    public User getUserByUsername(String username) {
        return userMapper.findByUsername(username);
    }
    
    public List<User> getAllUsers() {
        return userMapper.findAll();
    }
    
    // 新增
    public int addUser(User user) {
    System.out.println("Service层 - 添加用户: " + user.getUsername());
    int result = userMapper.insert(user);
    System.out.println("Service层 - 插入结果: " + result);
    return result;
}
    
    // 修改
    public int updateUser(User user) {
        return userMapper.update(user);
    }
    
    // 删除
    public int deleteUser(Integer id) {
        return userMapper.deleteById(id);
    }
}