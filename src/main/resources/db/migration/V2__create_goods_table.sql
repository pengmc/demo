

CREATE TABLE `t_order` (
                         `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                         `order_no` VARCHAR(32),
                         `user_id` BIGINT,
                         `total_amount` DECIMAL(10,2),
                         `status` TINYINT,
                         `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
);
