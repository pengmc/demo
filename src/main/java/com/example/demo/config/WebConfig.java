//package com.example.demo.config;
//
//import com.example.demo.interceptor.AuthInterceptor;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//import javax.annotation.Resource;
//
//@Configuration
//public class WebConfig implements WebMvcConfigurer {
//    @Resource
//    private AuthInterceptor authInterceptor;
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(authInterceptor)
//                .addPathPatterns("/**")
//                .excludePathPatterns("/auth/login", "/auth/register");
//    }// 登录接口放行，不需要token
//
//}
