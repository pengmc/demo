package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.User;

import java.util.List;

public interface UserService extends IService<User> {
    // 自己定义的业务方法
    List<User> getUserByAge(Integer age);

    int insertUser(User user);

    List<User> list();

    int editUser(User user);

    int deleteUser(int id);

//    String login(User user);

    int register(User user);


}
