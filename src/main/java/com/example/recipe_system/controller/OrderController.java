package com.example.recipe_system.controller;

import com.example.recipe_system.entity.Order;
import com.example.recipe_system.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    // 查询
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Integer id) {
        return orderService.getOrderById(id);
    }
    
    @GetMapping("/no/{orderNo}")
    public Order getOrderByOrderNo(@PathVariable String orderNo) {
        return orderService.getOrderByOrderNo(orderNo);
    }
    
    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUserId(@PathVariable Integer userId) {
        return orderService.getOrdersByUserId(userId);
    }
    
    @GetMapping("/user/{userId}/status/{status}")
    public List<Order> getOrdersByUserIdAndStatus(@PathVariable Integer userId, @PathVariable String status) {
        return orderService.getOrdersByUserIdAndStatus(userId, status);
    }
    
    @GetMapping("/list")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
    
    // 新增
    @PostMapping("/add")
    public String addOrder(@RequestBody Order order) {
        int result = orderService.addOrder(order);
        return result > 0 ? "创建订单成功" : "创建订单失败";
    }
    
    // 修改订单状态
    @PutMapping("/status")
    public String updateOrderStatus(@RequestBody Order order) {
        int result = orderService.updateOrderStatus(order);
        return result > 0 ? "更新状态成功" : "更新状态失败";
    }
    
    // 删除
    @DeleteMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Integer id) {
        int result = orderService.deleteOrder(id);
        return result > 0 ? "删除订单成功" : "删除订单失败";
    }
}