package com.dynamicmeta;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 动态元数据服务主应用类
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@SpringBootApplication
@MapperScan("com.dynamicmeta.mapper")
public class DynamicMetadataServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DynamicMetadataServiceApplication.class, args);
    }
}