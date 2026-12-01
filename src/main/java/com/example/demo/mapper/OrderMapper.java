package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.Order;
import org.apache.ibatis.annotations.*;

@Mapper
public interface OrderMapper {
    @Insert("INSERT INTO t_order(order_no,user_id,total_amount,status,create_time) " +
            "VALUES(#{orderNo},#{userId},#{totalAmount},#{status},#{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);

    @Update("UPDATE `t_order` SET status = 3 WHERE id = #{orderId} AND status = 1")
    int cancelOrder(@Param("orderId") Long orderId);

    @Update("UPDATE t_goods SET stock = stock + 1 WHERE id = #{goodsId}")
    int addStock(@Param("goodsId") Long goodsId);

    @Select("select * from t_order where id=#{id}")
    Order selectById(Long id);

}
