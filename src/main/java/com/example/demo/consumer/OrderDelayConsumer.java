//package com.example.demo.consumer;
//
//import com.example.demo.dto.OrderDelayMsg;
//import com.example.demo.entity.Order;
//import com.example.demo.mapper.GoodsMapper;
//import com.example.demo.mapper.OrderMapper;
//import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
//import org.apache.rocketmq.spring.core.RocketMQListener;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.redis.core.StringRedisTemplate;
//import org.springframework.stereotype.Component;
//import org.springframework.transaction.annotation.Transactional;
//
//import javax.annotation.Resource;
//
//@Component
//@RocketMQMessageListener(
//        topic = "order_delay_topic",
//        consumerGroup = "order-delay-consumer-group"
//)
//public class OrderDelayConsumer implements RocketMQListener<OrderDelayMsg> {
//
//    @Resource
//    private OrderMapper orderMapper;
//    @Resource
//    private GoodsMapper goodsMapper;
//    @Autowired
//    private StringRedisTemplate stringRedisTemplate;
//
//
//    private static final String SECKILL_STOCK_KEY = "seckill:stock:";
//    private static final String SECKILL_ORDER_KEY = "seckill:order:";
//
//    @Override
//    public void onMessage(OrderDelayMsg msg) {
//        Long orderId = msg.getOrderId();
//        Integer quantity = msg.getQuantity();
//        Long goodId = msg.getGoodId();
//
//        // 1. 查询订单
//        Order order = orderMapper.selectById(orderId);
//        System.out.println(quantity+"1231231");
//
//        if (order == null) {
//            // 订单不存在，不要重试，直接ack结束这条消息
//            System.out.println("订单不存在，直接结束");
//            return;
//        }
//        // 已经支付/已经取消，直接跳过，ack结束
//        if (!Integer.valueOf(1).equals(order.getStatus())) {
//            System.out.println("已支付，直接结束");
//            return;
//        }
//
//        // 2. 事务：修改订单状态 + 恢复DB库存
//        boolean ok = cancelOrderAndReturnStock(orderId,goodId, quantity);
//        if (!ok) {
//            // ✅ 重点：这里抛出异常！SpringRocketMQ收到异常 → 不ACK，Broker重试
//            System.out.println("取消订单失败，重试，orderId="+orderId);
//            throw new RuntimeException("取消订单失败，需要重试");
//        }
//
//        // 3. 恢复Redis预扣库存 + 清除用户防重标记（秒杀场景）
//        // stringRedisTemplate.opsForValue().increment(SECKILL_STOCK_KEY + order.getOrderNo());
//        // String userKey = SECKILL_ORDER_KEY + order.getOrderNo() + ":" + userId;
//        // stringRedisTemplate.delete(userKey);
//
//        System.out.println("【RocketMQ延迟】订单超时取消，归还库存，orderId=" + orderId);
//    }
//
//    @Transactional(rollbackFor = Exception.class)
//    public boolean cancelOrderAndReturnStock(Long orderId, Long goodId,Integer quantity) {
//        // 条件更新：只有未支付才取消（幂等！）
//        int affectRow = orderMapper.cancelOrder(orderId);
//        if (affectRow <= 0) {
//            return false;
//        }
//        // DB库存+1
//        goodsMapper.addStork(goodId,quantity);
//        return true;
//    }
//}
