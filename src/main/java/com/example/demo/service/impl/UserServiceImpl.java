package com.example.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.common.Result;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import com.example.demo.util.JwtUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    // 注入mapper
    @Resource
    private UserMapper userMapper;
    @Resource
    JwtUtil jwtUtil;

    @Override
    public List<User> getUserByAge(Integer age) {
        // 可以在这里加业务判断！这就是Service的作用
        if (age == null || age < 0) {
            throw new RuntimeException("年龄不合法");
        }
        // 调用自己写的mapper方法
        return userMapper.selectByAge(age);
    }

    @Resource
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public int insertUser(User user){
        return userMapper.insertUser(user);
    }

    @Override
    public List<User> list(){
        return userMapper.getList();
    }

    public int editUser(User user){
        return userMapper.edit(user);
    }

    public int deleteUser(int id){
        return userMapper.deleted(id);
    }

//    public String login(User user){
//        // 判空，推荐用工具，这里手写
//        if(user.getUsername() == null || "".equals(user.getUsername())
//                || user.getPassword() == null || "".equals(user.getPassword())){
//            throw new RuntimeException("账号或者密码不能为空");
//        }
//
//        List<User> row = userMapper.findUser(user);
////        System.out.println( row.getPassword() == equals(user.getPassword()));
//        if( row.size() > 0 && row.get(0) != null && row.get(0).getPassword().equals(user.getPassword())){
////          return 1;
//            String token = jwtUtil.generateToken(row.get(0).getId(),"admin");
//            return token;
//        }else{
//            throw new RuntimeException("账号或者密码错误");
//        }
//    }

    public int register(User user) {
        // 非空校验放最前面（最好提前，不要查库之后才校验）
        if(user.getUsername()==null || "".equals(user.getUsername()) || user.getPassword()==null || "".equals(user.getPassword())){
            throw new RuntimeException("账号密码不能为空");
        }
        // 根据用户名查询用户
        List<User> row = userMapper.findUser(user);
        System.out.println(row);
        // 判断集合不为空 → 代表用户名已存在
        if (!row.isEmpty()) {
            throw new RuntimeException("用户已注册");
        }
        User Authuser = new User();
        Authuser.setPassword(passwordEncoder.encode("123456"));
        Authuser.setUsername(user.getUsername());
        // 不存在就插入
        return userMapper.register(Authuser);
    }

}
