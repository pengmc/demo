package com.example.demo.consumer;

import com.example.demo.config.RabbitConfig;
import com.example.demo.entity.Order;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {
    @RabbitListener(queues = RabbitConfig.ORDER_QUEUE)
    public void listenOrder(Order order){
        System.out.println("【MQ收到订单消息，异步处理】订单号："+order.getOrderNo());
        // 这里写异步逻辑：发短信、推送、统计日志
    }
}
