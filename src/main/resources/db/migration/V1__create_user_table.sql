CREATE TABLE `t_user` (
                        `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
                        `username` VARCHAR(50) NOT NULL COMMENT '用户名',
                        `age` INT COMMENT '年龄',
                            -- 在这里直接定义联合索引
--                             INDEX idx_age_name_id (age, username, id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
