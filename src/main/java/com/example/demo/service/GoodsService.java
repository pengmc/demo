package com.example.demo.service;

import com.example.demo.entity.Goods;
import com.example.demo.entity.Skus;

import java.math.BigDecimal;
import java.util.List;

public interface GoodsService {
    void createGoods(Goods goods);
     Goods getGoods(Integer id);
}
