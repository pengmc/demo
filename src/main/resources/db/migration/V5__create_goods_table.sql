CREATE TABLE `t_skus` (
                         `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                        skus_name VARCHAR(32) ,
                        good_id BIGINT,
                        stock INT,
                        price DECIMAL(10,2),
                          img VARCHAR(64),
                         `create_dt` DATETIME DEFAULT CURRENT_TIMESTAMP
);

ALTER TABLE t_order ADD COLUMN quantity BIGINT NULL COMMENT '库存';
