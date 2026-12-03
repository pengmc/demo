package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.demo.entity.Goods;
import com.example.demo.entity.Skus;
import com.example.demo.mapper.GoodsMapper;
import com.example.demo.mapper.SkusMapper;
import com.example.demo.service.GoodsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class GoodsServiceImpl implements GoodsService {
    @Resource
    private  GoodsMapper goodsMapper;

    @Resource
    private SkusMapper skusMapper;
    @Transactional(rollbackFor = Exception.class)
    public void createGoods(Goods goods){

         goodsMapper.insert(goods);
        if (goods == null) {
            throw new RuntimeException("商品不存在");
        }
         List<Skus> skus = goods.getSkusList();

        // 2. 给每一个 SKU 绑定刚才生成的 商品 ID
        if (skus != null && !skus.isEmpty()) {
            for (Skus sku : skus) {
                sku.setGoodId(goods.getId()); // 👈 核心：绑定外键
//                sku.setOrderNo();
                skusMapper.insert(sku);
            }
        }
    }

    public Goods getGoods(Integer id){
        Goods goods = goodsMapper.selectById(id);
        if (goods == null) {
            throw new RuntimeException("商品不存在");
        }
        List<Skus> skus= skusMapper.selectList(
                Wrappers.<Skus>lambdaQuery()
                .eq(Skus::getGoodId, id)
                .orderByDesc(Skus::getId)
        );
        System.out.println(skus);
         goods.setSkusList(skus);
        return goods;
    }
}
