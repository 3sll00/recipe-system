package com.example.recipe_system.mapper;

import com.example.recipe_system.entity.Order;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface OrderMapper {
    
    // 查询
    @Select("SELECT * FROM `order` WHERE id = #{id}")
    Order findById(Integer id);
    
    @Select("SELECT * FROM `order` WHERE order_no = #{orderNo}")
    Order findByOrderNo(String orderNo);
    
    @Select("SELECT * FROM `order` WHERE user_id = #{userId}")
    List<Order> findByUserId(Integer userId);
    
    @Select("SELECT * FROM `order` WHERE user_id = #{userId} AND status = #{status}")
    List<Order> findByUserIdAndStatus(Integer userId, String status);
    
    @Select("SELECT * FROM `order`")
    List<Order> findAll();
    
    // 新增
    @Insert("INSERT INTO `order`(order_no, user_id, recipe_id, quantity, unit_price, total_price, delivery_address, delivery_time, special_requests, status, remark, create_time) VALUES(#{orderNo}, #{userId}, #{recipeId}, #{quantity}, #{unitPrice}, #{totalPrice}, #{deliveryAddress}, #{deliveryTime}, #{specialRequests}, #{status}, #{remark}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);
    
    // 修改
    @Update("UPDATE `order` SET status=#{status}, remark=#{remark}, update_time=NOW() WHERE id=#{id}")
    int updateStatus(Order order);
    
    // 删除
    @Delete("DELETE FROM `order` WHERE id=#{id}")
    int deleteById(Integer id);
}