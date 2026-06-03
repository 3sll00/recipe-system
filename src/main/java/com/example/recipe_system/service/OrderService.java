package com.example.recipe_system.service;

import com.example.recipe_system.entity.Order;
import com.example.recipe_system.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    
    @Autowired
    private OrderMapper orderMapper;
    
    // 查询
    public Order getOrderById(Integer id) {
        return orderMapper.findById(id);
    }
    
    public Order getOrderByOrderNo(String orderNo) {
        return orderMapper.findByOrderNo(orderNo);
    }
    
    public List<Order> getOrdersByUserId(Integer userId) {
        return orderMapper.findByUserId(userId);
    }
    
    public List<Order> getOrdersByUserIdAndStatus(Integer userId, String status) {
        return orderMapper.findByUserIdAndStatus(userId, status);
    }
    
    public List<Order> getAllOrders() {
        return orderMapper.findAll();
    }
    
    // 新增（自动生成订单号）
    public int addOrder(Order order) {
        order.setOrderNo(UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase());
        return orderMapper.insert(order);
    }
    
    // 修改订单状态
    public int updateOrderStatus(Order order) {
        return orderMapper.updateStatus(order);
    }
    
    // 删除
    public int deleteOrder(Integer id) {
        return orderMapper.deleteById(id);
    }
}