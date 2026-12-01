package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.math.BigDecimal;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Resource
    private OrderService orderService;

    @PostMapping("/create")
    public Result<String> createOrder(
            @RequestParam Long userId,
            @RequestParam Long goodsId,
            @RequestParam Integer buyNum,
            @RequestParam BigDecimal amount
    ) {
        orderService.createOrder(userId, goodsId, buyNum, amount);
        return Result.success("下单成功");
    }

}
