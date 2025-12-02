package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 映射上传目录到静态资源
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:src/main/resources/static/uploads/");

        // 如果上面的路径不行，也可以尝试使用绝对路径
        // String projectPath = System.getProperty("user.dir");
        // registry.addResourceHandler("/uploads/**")
        //         .addResourceLocations("file:" + projectPath + "/src/main/resources/static/uploads/");
    }
}