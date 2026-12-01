package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.*;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface UserMapper extends BaseMapper<User> {

    // 自定义：根据年龄查询用户，注解方式写SQL
    @Select("select * from t_user where age = #{age}")
    List<User> selectByAge(@Param("age") Integer age);

    @Insert("insert into t_user (username,age) values (#{username},#{age})")
    int insertUser(User user);

    @Select("select id,username,role from t_user")
    List<User> getList();

    @Update("update t_user set username=#{username} ,age=#{age} where id=#{id}")
    int edit(User user);

    @Delete("delete from t_user where id=#{id}")
    int deleted(int id);

    @Insert("insert into t_user (username,password) values (#{username},#{password})")
    int register(User user);

    // 登录查询
    @Select("select * from t_user where username = #{username} ")
    List<User> findUser(User user);
}

