package com.example.recipe_system.interceptor;

import com.example.recipe_system.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 登录接口放行
        if (request.getRequestURI().contains("/login")) {
            return true;
        }
        
        // 获取 token
        String token = request.getHeader("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            response.setStatus(401);
            response.getWriter().write("未登录");
            return false;
        }
        
        token = token.substring(7);
        
        // 验证 token
        if (!jwtUtil.validateToken(token)) {
            response.setStatus(401);
            response.getWriter().write("token无效或已过期");
            return false;
        }
        
        return true;
    }
}