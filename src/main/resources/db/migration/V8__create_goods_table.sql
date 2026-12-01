CREATE TABLE `t_goods` (
                           `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                           `goods_name` VARCHAR(100),
                           `type` INT COMMENT '类型',
                            img VARCHAR(255) NULL COMMENT '商品图片'

);