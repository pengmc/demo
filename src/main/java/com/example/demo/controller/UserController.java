package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.dto.UserAddDTO;
import com.example.demo.dto.UserUpdateDTO;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;


    @GetMapping
    public Result<List<User>> findAll(){
        List<User> users = userService.list();
        return Result.success(users);
    }

    @GetMapping("/age")
    public Result<List<User>> getByAge(@RequestParam Integer age){
        List<User> list = userService.getUserByAge(age);
        return Result.success(list);
    }

//    @PostMapping
//    public  Result<String> add(@Valid @RequestBody UserAddDTO dto){
//        User user = new User();
//        user.setAge(dto.getAge());
//        user.setUsername(dto.getUsername());
//        int row = userService.insertUser(user);
//        return Result.success("新增成功");
//    }

//    @PutMapping
//    public  Result<Integer> eidt(@Valid @RequestBody UserUpdateDTO dto){
//        User user = new User();
//        user.setUsername(dto.getUsername());
//        user.setId(dto.getId());
//        user.setAge(dto.getAge());
//        int row = userService.editUser(user);
//        return Result.success(row);
//    }

    @DeleteMapping
    public Result<Integer> deleted(@RequestParam Integer id){
        Integer row = userService.deleteUser(id);
        return Result.success(row);
    }
}
