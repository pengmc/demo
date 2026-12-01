package com.example.demo.controller;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.demo.common.Result;
import com.example.demo.entity.LoginUser;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import com.example.demo.util.JwtUtil;
import com.example.demo.util.RedisUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("auth")
public class authController {

    @Resource
    private RedisUtil redisUtil;
    @Resource
    private UserService userService;

    @Resource
    private AuthenticationManager authenticationManager;
    @Resource
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<Map<String,Object>> login(@RequestBody User loginUser){
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginUser.getUsername(),loginUser.getPassword())
        );
        LoginUser loginUser1 = (LoginUser) auth.getPrincipal();
        // 2. 再拿到你真正的 User 实体（包含了 id, age 等）
        User user = loginUser1.getUser();
        String token = jwtUtil.generateToken(user.getUsername());
        Map<String,Object> result = new HashMap<>();
        result.put("token",token);
        result.put("username",user.getUsername());
        result.put("role",user.getRole());
        return Result.success(result);
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody User user){
        userService.register(user);
        return Result.success("注册成功");
    }

    @PostMapping("/logout")
    public Result<String> logout(HttpServletRequest request){
        String token = request.getHeader("Authorization").substring(7);
        redisUtil.blackToken(token,3600);
        return Result.success("退出成功");
    }


}
