package com.example.demo.controller;
import com.example.demo.common.Result;
import com.example.demo.entity.Goods;
import com.example.demo.entity.Skus;
import com.example.demo.service.GoodsService;
import com.example.demo.service.OrderService;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/goods")
public class GoodsController {

    @Resource
    private GoodsService goodsService;

    @PostMapping("/create")
    public Result<String> createOrder(@RequestBody Goods goods) {
        goodsService.createGoods(goods);
        return Result.success("添加成功");
    }

    @GetMapping
    public Result<Goods> getGoods(@Param("id") Integer id){
        Goods goods = goodsService.getGoods(id);
        return Result.success(goods);
    }
}
