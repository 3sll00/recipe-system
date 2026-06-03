package com.example.recipe_system.controller;

import com.example.recipe_system.entity.User;
import com.example.recipe_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.recipe_system.dto.LoginRequest;
import com.example.recipe_system.dto.LoginResponse;
import com.example.recipe_system.utils.JwtUtil;



@RestController
@RequestMapping("/api/user")
public class UserController {
    
    @Autowired
    private UserService userService;

    @Autowired
private JwtUtil jwtUtil;

    
@PostMapping("/login")
public LoginResponse login(@RequestBody LoginRequest loginRequest) {
    System.out.println("=== 登录请求开始 ===");
    System.out.println("用户名: " + loginRequest.getUsername());
    System.out.println("密码: " + loginRequest.getPassword());
    
    // 根据用户名查询用户
    User user = userService.getUserByUsername(loginRequest.getUsername());
    System.out.println("查询到的用户: " + user);
    
    if (user == null) {
        throw new RuntimeException("用户不存在");
    }
    
    // 直接比较明文密码（不用 BCrypt）
    if (!loginRequest.getPassword().equals(user.getPassword())) {
        System.out.println("密码错误");
        throw new RuntimeException("密码错误");
    }
    
    System.out.println("密码验证成功");
    
    // 生成 token
    String token = jwtUtil.generateToken(user.getId(), user.getUsername());
    System.out.println("生成的 token: " + token);
    
    return new LoginResponse(
        user.getId(),
        user.getUsername(),
        user.getNickname(),
        token
    );
}
    // 查询
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Integer id) {
        return userService.getUserById(id);
    }
    
    @GetMapping("/username/{username}")
    public User getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }
    
    @GetMapping("/list")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
    // 新增
    @PostMapping("/add")
    public String addUser(@RequestBody User user) {
    System.out.println("=== 添加用户 ===");
    System.out.println("用户名: " + user.getUsername());
    System.out.println("密码: " + user.getPassword());
    System.out.println("昵称: " + user.getNickname());
    
    try {
        int result = userService.addUser(user);
        System.out.println("数据库返回结果: " + result);
        return result > 0 ? "添加成功" : "添加失败";
    } catch (Exception e) {
        System.out.println("异常信息: " + e.getMessage());
        e.printStackTrace();
        return "添加失败: " + e.getMessage();
    }
}
    
    // 修改
    @PutMapping("/update")
    public String updateUser(@RequestBody User user) {
        int result = userService.updateUser(user);
        return result > 0 ? "修改成功" : "修改失败";
    }
    
    // 删除
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Integer id) {
        int result = userService.deleteUser(id);
        return result > 0 ? "删除成功" : "删除失败";
    }
}