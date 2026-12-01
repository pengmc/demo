package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.Order;
import java.math.BigDecimal;

public interface OrderService  {
    void createOrder(Long userId, Long goodsId, Integer buyNum, BigDecimal amount);
}
