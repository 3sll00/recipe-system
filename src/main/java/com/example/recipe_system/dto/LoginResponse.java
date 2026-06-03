package com.example.recipe_system.dto;

public class LoginResponse {
    private Integer userId;
    private String username;
    private String nickname;
    private String token;
    
    public LoginResponse(Integer userId, String username, String nickname, String token) {
        this.userId = userId;
        this.username = username;
        this.nickname = nickname;
        this.token = token;
    }
    
    // Getters and Setters
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}