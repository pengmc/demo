package com.example.demo.entity;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class LoginUser implements UserDetails {

    // ★ 核心：将你的原始 User 实体包装进来
    private final User user;

    public LoginUser(User user) {
        this.user = user;
    }

    // 暴露原始 User 实体，方便后续在 Controller 中获取用户 ID、年龄等业务信息
    public User getUser() {
        return user;
    }

    // 1. 权限集合（将你的 role 转换为 Spring Security 认识的格式）
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // 假设 1 是管理员，0 是普通用户。必须以 "ROLE_" 开头
        String roleName = (user.getRole() != null && user.getRole() == 1) ? "ROLE_ADMIN" : "ROLE_USER";
        return Collections.singletonList(new SimpleGrantedAuthority(roleName));
    }

    // 2. 密码（从数据库查出来的密文）
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    // 3. 用户名
    @Override
    public String getUsername() {
        return user.getUsername();
    }

    // 4. 账号是否未过期
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    // 5. 账号是否未锁定
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    // 6. 密码是否未过期
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    // 7. 账号是否被启用
    @Override
    public boolean isEnabled() {
        return true;
    }
}