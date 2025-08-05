package com.moon;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.moon.config.CustomTableConfig;

@EnableConfigurationProperties(CustomTableConfig.class)
@SpringBootApplication
@MapperScan("com.moon.mapper")
public class CreateUserInfoApplication {
    public static void main(String[] args) {
        SpringApplication.run(CreateUserInfoApplication.class, args);
    }
}