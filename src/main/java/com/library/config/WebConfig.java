package com.library.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web 全局配置类
 * 主要配置跨域（CORS），允许前端项目访问后端接口
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * 配置跨域规则
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")                          // 拦截所有接口路径
                .allowedOriginPatterns("*")                 // 允许所有来源（开发阶段方便）
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")  // 允许的请求方法
                .allowedHeaders("*")                        // 允许所有请求头
                .allowCredentials(true)                     // 允许携带 Cookie
                .maxAge(3600);                              // 预检请求缓存时间（秒）
    }
}
