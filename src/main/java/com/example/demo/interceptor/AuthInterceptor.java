//package com.example.demo.interceptor;
//
//import com.example.demo.common.Result;
//import com.example.demo.util.JwtUtil;
//import com.example.demo.util.RedisUtil;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.JwtException;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.HandlerInterceptor;
//
//import javax.annotation.Resource;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@Component
//public class AuthInterceptor implements HandlerInterceptor {
//
//    @Resource
//    private JwtUtil jwtUtil;
//    @Resource
//    private RedisUtil redisUtil;
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    @Override
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        response.setContentType("application/json;charset=utf-8");
//        String header = request.getHeader("Authorization");
//        // 1. 没有token或者格式不对
//        if (header == null || !header.startsWith("Bearer ")) {
//            mapper.writeValue(response.getWriter(), Result.fail(401, "未登录，请携带token"));
//            response.getWriter().flush();
//            return false;
//        }
//        String token = header.substring(7);
//
//        try {
//            // 2. 黑名单
//            if (redisUtil.isBlack(token)) {
//                mapper.writeValue(response.getWriter(), Result.fail(401, "token已失效，请重新登录"));
//                response.getWriter().flush();
//                return false;
//            }
//            // 3. jwt过期
//            if (jwtUtil.isExpired(token)) {
//                mapper.writeValue(response.getWriter(), Result.fail(401, "token过期"));
//                response.getWriter().flush();
//                return false;
//            }
//            // 4. 解析token
//            Claims claims = jwtUtil.parseToken(token);
//            System.out.println(claims+"1231231");
//            Long userId = Long.valueOf(claims.get("userId").toString());
//            String role = claims.get("role").toString();
//
//            request.setAttribute("userId", userId);
//            request.setAttribute("role", role);
//
//            // 权限校验示例
////            String uri = request.getRequestURI();
////            if(uri.contains("/goods/create") || uri.contains("/order/create")){
////                if(!"admin".equals(role)){
////                    mapper.writeValue(response.getWriter(), Result.fail(403,"权限不足，需要管理员"));
////                    response.getWriter().flush();
////                    return false;
////                }
////            }
//        } catch (JwtException e) {
//            // token格式非法、签名错误都会走到这里！这就是 "token??" 的高发来源
//            mapper.writeValue(response.getWriter(), Result.fail(401, "token非法"));
//            response.getWriter().flush();
//            return false;
//        }
//        return true;
//    }
//}
