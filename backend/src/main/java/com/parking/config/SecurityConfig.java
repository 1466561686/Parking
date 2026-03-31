package com.parking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .csrf().disable() // 禁用 CSRF 保护，适用于开发环境
            .authorizeRequests()
                .antMatchers("/api/**").permitAll() // 允许所有 API 接口
            .and()
            .formLogin().disable() // 禁用默认的表单登录
            .httpBasic().disable(); // 禁用 HTTP 基本认证
    }
}
