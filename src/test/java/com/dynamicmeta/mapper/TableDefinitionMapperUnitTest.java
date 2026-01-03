package com.dynamicmeta.mapper;

import com.dynamicmeta.entity.TableDefinition;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * TableDefinitionMapper单元测试类
 * 
 * 测试Mapper接口的基本功能，不依赖Spring上下文。
 * 主要验证实体类和接口定义的正确性。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
class TableDefinitionMapperUnitTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void testTableDefinitionEntityCreation() throws Exception {
        // 测试TableDefinition实体类的基本功能
        TableDefinition table = new TableDefinition("table1", "user_info", "用户信息");
        table.setDescription("用户基本信息表");
        table.setCategory("user");
        table.setCreatedBy("admin");
        table.setUpdatedBy("admin");
        
        // 设置扩展属性
        JsonNode extendedProps = objectMapper.readTree("{\"icon\":\"user\",\"color\":\"blue\"}");
        table.setExtendedProperties(extendedProps);

        // 验证基本属性
        assertThat(table.getTableId()).isEqualTo("table1");
        assertThat(table.getTableName()).isEqualTo("user_info");
        assertThat(table.getDisplayName()).isEqualTo("用户信息");
        assertThat(table.getDescription()).isEqualTo("用户基本信息表");
        assertThat(table.getCategory()).isEqualTo("user");
        assertThat(table.getCreatedBy()).isEqualTo("admin");
        assertThat(table.getUpdatedBy()).isEqualTo("admin");
        assertThat(table.getIsActive()).isTrue();
        assertThat(table.getVersion()).isEqualTo("1.0");

        // 验证扩展属性
        assertThat(table.getExtendedProperties()).isNotNull();
        assertThat(table.getExtendedProperties().get("icon").asText()).isEqualTo("user");
        assertThat(table.getExtendedProperties().get("color").asText()).isEqualTo("blue");

        // 验证业务方法
        assertThat(table.isActive()).isTrue();
        
        table.deactivate();
        assertThat(table.getIsActive()).isFalse();
        assertThat(table.isActive()).isFalse();
        
        table.activate();
        assertThat(table.getIsActive()).isTrue();
        assertThat(table.isActive()).isTrue();
    }

    @Test
    void testTableDefinitionBusinessMethods() {
        TableDefinition table = new TableDefinition("table2", "product_info", "产品信息");
        
        // 测试更新基本信息
        table.updateBasicInfo("新产品信息", "更新后的描述", "product", "updater");
        assertThat(table.getDisplayName()).isEqualTo("新产品信息");
        assertThat(table.getDescription()).isEqualTo("更新后的描述");
        assertThat(table.getCategory()).isEqualTo("product");
        assertThat(table.getUpdatedBy()).isEqualTo("updater");
        assertThat(table.getUpdatedAt()).isNotNull();
    }

    @Test
    void testTableDefinitionEqualsAndHashCode() {
        TableDefinition table1 = new TableDefinition("table1", "user_info", "用户信息");
        TableDefinition table2 = new TableDefinition("table1", "user_info", "用户信息");
        TableDefinition table3 = new TableDefinition("table2", "product_info", "产品信息");

        // 测试equals方法（基于tableId）
        assertThat(table1).isEqualTo(table2);
        assertThat(table1).isNotEqualTo(table3);
        assertThat(table1).isNotEqualTo(null);
        assertThat(table1).isEqualTo(table1);

        // 测试hashCode方法
        assertThat(table1.hashCode()).isEqualTo(table2.hashCode());
        assertThat(table1.hashCode()).isNotEqualTo(table3.hashCode());
    }

    @Test
    void testTableDefinitionToString() {
        TableDefinition table = new TableDefinition("table1", "user_info", "用户信息");
        table.setDescription("用户基本信息表");
        table.setCategory("user");
        
        String toString = table.toString();
        assertThat(toString).contains("tableId='table1'");
        assertThat(toString).contains("tableName='user_info'");
        assertThat(toString).contains("displayName='用户信息'");
        assertThat(toString).contains("description='用户基本信息表'");
        assertThat(toString).contains("category='user'");
    }

    @Test
    void testTableDefinitionDefaultValues() {
        TableDefinition table = new TableDefinition();
        
        // 验证默认值
        assertThat(table.getIsActive()).isTrue();
        assertThat(table.getVersion()).isEqualTo("1.0");
        assertThat(table.getCreatedAt()).isNotNull();
        assertThat(table.getUpdatedAt()).isNotNull();
        
        // 验证时间戳在合理范围内（最近1秒内创建）
        LocalDateTime now = LocalDateTime.now();
        assertThat(table.getCreatedAt()).isBefore(now.plusSeconds(1));
        assertThat(table.getCreatedAt()).isAfter(now.minusSeconds(1));
    }

    @Test
    void testMapperInterfaceExists() {
        // 验证Mapper接口存在且可以实例化（通过反射）
        Class<?> mapperClass = TableDefinitionMapper.class;
        assertThat(mapperClass).isNotNull();
        assertThat(mapperClass.isInterface()).isTrue();
        
        // 验证关键方法存在
        try {
            mapperClass.getMethod("selectByTableName", String.class);
            mapperClass.getMethod("existsByTableName", String.class);
            mapperClass.getMethod("selectByCategory", String.class);
            mapperClass.getMethod("selectAllActiveOrderByName");
            mapperClass.getMethod("countActive");
        } catch (NoSuchMethodException e) {
            throw new AssertionError("Mapper接口缺少必要的方法", e);
        }
    }

    @Test
    void testExtendedPropertiesHandling() throws Exception {
        TableDefinition table = new TableDefinition("table1", "test_table", "测试表");
        
        // 测试设置复杂的扩展属性
        String jsonString = """
            {
                "ui": {
                    "icon": "table",
                    "color": "#1890ff",
                    "columns": ["id", "name", "status"]
                },
                "permissions": {
                    "read": true,
                    "write": false,
                    "delete": false
                },
                "metadata": {
                    "version": "2.0",
                    "lastModified": "2025-01-03T10:00:00"
                }
            }
            """;
        
        JsonNode extendedProps = objectMapper.readTree(jsonString);
        table.updateExtendedProperties(extendedProps, "admin");
        
        // 验证扩展属性正确存储
        JsonNode storedProps = table.getExtendedProperties();
        assertThat(storedProps).isNotNull();
        assertThat(storedProps.get("ui").get("icon").asText()).isEqualTo("table");
        assertThat(storedProps.get("ui").get("color").asText()).isEqualTo("#1890ff");
        assertThat(storedProps.get("permissions").get("read").asBoolean()).isTrue();
        assertThat(storedProps.get("permissions").get("write").asBoolean()).isFalse();
        assertThat(storedProps.get("metadata").get("version").asText()).isEqualTo("2.0");
        
        // 验证更新人和更新时间被正确设置
        assertThat(table.getUpdatedBy()).isEqualTo("admin");
        assertThat(table.getUpdatedAt()).isNotNull();
    }
}