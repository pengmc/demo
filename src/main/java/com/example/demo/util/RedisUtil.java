package com.example.demo.util;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Component
public class RedisUtil {
    @Resource
    private RedisTemplate<String,Object> redisTemplate;

    public void set(String key,Object value,long time){
        redisTemplate.opsForValue().set(key,value,time, TimeUnit.SECONDS);
    }
    public Object get(String key){
        return redisTemplate.opsForValue().get(key);
    }
    public void del(String key){
        redisTemplate.delete(key);
    }
    // token黑名单，退出登录放入黑名单
    public void blackToken(String token,long expireSec){
        set("token:black:"+token,"1",expireSec);
    }
    public boolean isBlack(String token){
        return get("token:black:"+token) != null;
    }
}
