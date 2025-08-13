// 配置文件
package com.ptp.ptplatform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry.addMapping("/**")  // 允许所有路径跨源请求
                .allowedOrigins(
                        "http://localhost:3000"
//                        "http://team2.10813352.xyz"
                )
                .allowedMethods("GET","POST","DELETE","PUT","OPTIONS")  // 允许的请求方法
//                .allowedHeaders("*")  // 允许所有请求头（包括 Authorization）
                .allowCredentials(true);  // 是否允许携带凭证


    }
}
