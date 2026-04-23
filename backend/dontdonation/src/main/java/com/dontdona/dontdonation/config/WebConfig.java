package com.dontdona.dontdonation.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // http://localhost:8080/uploads/** 경로로 접근하면 
        // 프로젝트 루트의 uploads 폴더에서 파일을 찾습니다.
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
        
        // 또는 기본 정적 리소스 위치를 사용하려면 아무 설정 안 해도 
        // src/main/resources/static 아래 파일들을 읽을 수 있습니다.
    }
}
