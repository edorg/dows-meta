# 动态元数据服务 (Dynamic Metadata Service)

基于Spring Boot + MyBatis-Flex的企业级动态数据管理解决方案。

## 项目概述

动态元数据服务采用"元数据表 + 通用动态数据表"的设计模式，支持无DDL的动态表和字段管理，适配快速变化的业务需求。

### 核心特性

- **元数据驱动**：通过元数据定义动态表结构，无需修改数据库DDL
- **动态数据操作**：支持增删改查操作，数据验证基于元数据定义
- **自动JSON Schema生成**：基于元数据动态生成数据验证规则
- **企业级审计**：完整的数据变更追踪和合规检查
- **高性能**：支持批量操作、分页查询和并发访问
- **易于集成**：提供标准的Spring Boot Starter配置

## 技术栈

- **Java 17**
- **Spring Boot 3.2.1**
- **MyBatis-Flex 1.7.8**
- **H2 Database** (开发和测试)
- **Jackson** (JSON处理)
- **jqwik** (基于属性的测试)

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+

### 运行应用

```bash
# 编译项目
mvn clean compile

# 运行测试
mvn test

# 启动应用
mvn spring-boot:run
```

### 访问应用

- 应用地址: http://localhost:8080/api
- H2控制台: http://localhost:8080/api/h2-console
- 健康检查: http://localhost:8080/api/actuator/health

## 项目结构

```
src/
├── main/
│   ├── java/com/dynamicmeta/
│   │   ├── config/          # 配置类
│   │   └── DynamicMetadataServiceApplication.java
│   └── resources/
│       ├── application.yml  # 应用配置
│       └── schema.sql      # 数据库表结构
└── test/
    ├── java/com/dynamicmeta/
    └── resources/
        └── application-test.yml  # 测试配置
```

## 开发状态

当前项目处于开发阶段，已完成：

- [x] 项目基础设施搭建
- [x] Spring Boot + MyBatis-Flex 配置
- [x] H2数据库配置
- [x] 基础测试框架配置

## 许可证

本项目采用 MIT 许可证。