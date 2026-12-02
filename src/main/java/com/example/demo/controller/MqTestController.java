//package com.example.demo.controller;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class MqTestController {
//
//    @Value("${rocketmq.name-server:EMPTY}")
//    private String nameServerAddr;
//
//    @GetMapping("/test/rocket")
//    public String test() {
//        return "addr=[" + nameServerAddr + "]";
//    }
//}
