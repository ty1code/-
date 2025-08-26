package com.heart.config;

import com.heart.interceptor.LoginCheckInterceptor;
import com.heart.interceptor.LoginCheckInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 注册一个自定义的拦截器（LoginCheckInterceptor），并让它拦截所有（或指定）的 HTTP 请求，
 * 从而在请求到达具体的 Controller 方法之前，统一进行登录状态校验。
 */

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private LoginCheckInterceptor loginCheckInterceptor;

    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(loginCheckInterceptor).addPathPatterns("/**");
    }
}
