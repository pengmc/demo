package com.example.demo.dto;

import lombok.Data;

@Data
public class OrderDelayMsg {
    // 无参构造，必不可少！
    public OrderDelayMsg(){}

    private Long orderId;
    private Integer quantity;
    private Long goodId;
    // getter & setter
}
