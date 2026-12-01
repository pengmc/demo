-- 已有数据，先允许为空
ALTER TABLE t_user ADD COLUMN password VARCHAR(100) NULL COMMENT '密码';
