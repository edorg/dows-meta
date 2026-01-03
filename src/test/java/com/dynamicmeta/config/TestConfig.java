package com.dynamicmeta.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.TestPropertySource;

/**
 * 测试配置类
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@TestConfiguration
@TestPropertySource(locations = "classpath:application-test.yml")
public class TestConfig {

    /**
     * 测试专用配置Bean
     */
    @Bean
    public String testEnvironment() {
        return "test";
    }
}