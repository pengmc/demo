package com.example.demo.service.impl;

import com.example.demo.config.RabbitConfig;
import com.example.demo.dto.OrderDelayMsg;
import com.example.demo.entity.Order;
import com.example.demo.mapper.GoodsMapper;
import com.example.demo.mapper.OrderMapper;
import com.example.demo.service.OrderService;
//import org.apache.rocketmq.client.producer.SendResult;
//import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import javax.annotation.Resource;
import java.math.BigDecimal;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

@Service
public class OrderServiceImpl implements OrderService {

//    @Resource
//    private RocketMQTemplate rocketMQTemplate;
    @Resource
    private RabbitTemplate rabbitTemplate;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private GoodsMapper goodsMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createOrder(Long userId, Long goodsId, Integer buyNum, BigDecimal amount) {
        // 扣减库存
        int update = goodsMapper.deductStock(goodsId, buyNum);
        // 输出，自动换行
        System.out.println(goodsId);

        ;
        if (update <= 0) {
            throw new RuntimeException("库存不足，下单失败");
        }

        // 创建订单
        Order order = new Order();
        order.setOrderNo(generateOrderNo());
        order.setUserId(userId);
        order.setTotalAmount(amount);
        order.setStatus(1);
        long id = orderMapper.insert(order);
        // ✅ 直接拿id！数据库回填到order对象里了
        Long orderId = order.getId();
        System.out.println("生成的订单id = " + orderId);
//        System.out.println(id+"1111id");

        // ✅ 下单成功，发送MQ消息，异步处理（短信、日志、推送）
        rabbitTemplate.convertAndSend(RabbitConfig.ORDER_QUEUE,order);

//         下单成功，构建消息
        OrderDelayMsg msg = new OrderDelayMsg();
        msg.setOrderId(orderId);
        msg.setQuantity(buyNum);
        msg.setGoodId(goodsId);

        try {
        // 发送延迟消息，30分钟
//        SendResult result = rocketMQTemplate.syncSend(
//                "order_delay_topic",
//                MessageBuilder.withPayload(msg).build(),
//                3000,
//                3  // 延迟等级 16 = 30分钟
//        );
//        System.out.println("MQ发送结果：" + result.getSendStatus());
//        System.out.println("msgId：" + result.getMsgId());
    } catch (Exception e) {
        e.printStackTrace();
    }


        // 放开下面这行，测试事务回滚效果
        // int a = 1 / 0;
    }

    private String generateOrderNo() {
        return System.currentTimeMillis() + "";
    }
}
