package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.Goods;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

public interface GoodsMapper extends BaseMapper<Goods> {
    @Update("UPDATE t_goods SET stock = stock - #{num} WHERE id = #{goodsId} AND stock >= #{num}")
    int deductStock(@Param("goodsId") Long goodsId, @Param("num") Integer num);

    @Update("UPDATE t_goods SET stock = stock + #{num} WHERE id = #{goodsId} ")
    int addStork(@Param("goodsId") Long goodsId, @Param("num") Integer num);

//    @Insert("insert into t_goods (goods_name, stock) values(#{goodsName}, #{stock})")
//    void insert(String goodsName, Integer stock);
}
