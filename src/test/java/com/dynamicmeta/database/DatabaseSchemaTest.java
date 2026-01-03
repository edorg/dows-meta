package com.dynamicmeta.database;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 数据库表结构测试
 * 验证所有核心表是否正确创建
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@SpringBootTest
@ActiveProfiles("test")
class DatabaseSchemaTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void testTableDefinitionTableExists() {
        // 验证sys_table_definition表是否存在
        String sql = "SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_NAME = 'SYS_TABLE_DEFINITION'";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
        assertEquals(1, count, "sys_table_definition表应该存在");
    }

    @Test
    void testFieldDefinitionTableExists() {
        // 验证sys_field_definition表是否存在
        String sql = "SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_NAME = 'SYS_FIELD_DEFINITION'";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
        assertEquals(1, count, "sys_field_definition表应该存在");
    }

    @Test
    void testDynamicDataTableExists() {
        // 验证sys_dynamic_data表是否存在
        String sql = "SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_NAME = 'SYS_DYNAMIC_DATA'";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
        assertEquals(1, count, "sys_dynamic_data表应该存在");
    }

    @Test
    void testAuditLogTableExists() {
        // 验证sys_audit_log表是否存在
        String sql = "SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_NAME = 'SYS_AUDIT_LOG'";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
        assertEquals(1, count, "sys_audit_log表应该存在");
    }

    @Test
    void testTableDefinitionTableStructure() {
        // 验证sys_table_definition表结构
        String sql = "SELECT COLUMN_NAME, DATA_TYPE, IS_NULLABLE FROM INFORMATION_SCHEMA.COLUMNS " +
                    "WHERE TABLE_NAME = 'SYS_TABLE_DEFINITION' ORDER BY ORDINAL_POSITION";
        
        List<Map<String, Object>> columns = jdbcTemplate.queryForList(sql);
        
        // 验证关键字段存在
        assertTrue(columns.stream().anyMatch(col -> "TABLE_ID".equals(col.get("COLUMN_NAME"))), 
                  "应该包含table_id字段");
        assertTrue(columns.stream().anyMatch(col -> "TABLE_NAME".equals(col.get("COLUMN_NAME"))), 
                  "应该包含table_name字段");
        assertTrue(columns.stream().anyMatch(col -> "DISPLAY_NAME".equals(col.get("COLUMN_NAME"))), 
                  "应该包含display_name字段");
        assertTrue(columns.stream().anyMatch(col -> "EXTENDED_PROPERTIES".equals(col.get("COLUMN_NAME"))), 
                  "应该包含extended_properties字段");
    }

    @Test
    void testFieldDefinitionTableStructure() {
        // 验证sys_field_definition表结构
        String sql = "SELECT COLUMN_NAME, DATA_TYPE FROM INFORMATION_SCHEMA.COLUMNS " +
                    "WHERE TABLE_NAME = 'SYS_FIELD_DEFINITION' ORDER BY ORDINAL_POSITION";
        
        List<Map<String, Object>> columns = jdbcTemplate.queryForList(sql);
        
        // 验证关键字段存在
        assertTrue(columns.stream().anyMatch(col -> "FIELD_ID".equals(col.get("COLUMN_NAME"))), 
                  "应该包含field_id字段");
        assertTrue(columns.stream().anyMatch(col -> "TABLE_ID".equals(col.get("COLUMN_NAME"))), 
                  "应该包含table_id字段");
        assertTrue(columns.stream().anyMatch(col -> "FIELD_TYPE".equals(col.get("COLUMN_NAME"))), 
                  "应该包含field_type字段");
        assertTrue(columns.stream().anyMatch(col -> "VALIDATION_RULES".equals(col.get("COLUMN_NAME"))), 
                  "应该包含validation_rules字段");
    }

    @Test
    void testDynamicDataTableStructure() {
        // 验证sys_dynamic_data表结构
        String sql = "SELECT COLUMN_NAME, DATA_TYPE FROM INFORMATION_SCHEMA.COLUMNS " +
                    "WHERE TABLE_NAME = 'SYS_DYNAMIC_DATA' ORDER BY ORDINAL_POSITION";
        
        List<Map<String, Object>> columns = jdbcTemplate.queryForList(sql);
        
        // 验证关键字段存在
        assertTrue(columns.stream().anyMatch(col -> "DATA_ID".equals(col.get("COLUMN_NAME"))), 
                  "应该包含data_id字段");
        assertTrue(columns.stream().anyMatch(col -> "RECORD_ID".equals(col.get("COLUMN_NAME"))), 
                  "应该包含record_id字段");
        assertTrue(columns.stream().anyMatch(col -> "STRING_VALUE".equals(col.get("COLUMN_NAME"))), 
                  "应该包含string_value字段");
        assertTrue(columns.stream().anyMatch(col -> "NUMBER_VALUE".equals(col.get("COLUMN_NAME"))), 
                  "应该包含number_value字段");
        assertTrue(columns.stream().anyMatch(col -> "JSON_VALUE".equals(col.get("COLUMN_NAME"))), 
                  "应该包含json_value字段");
    }

    @Test
    void testIndexesExist() {
        // 验证重要索引是否存在
        String sql = "SELECT INDEX_NAME FROM INFORMATION_SCHEMA.INDEXES " +
                    "WHERE TABLE_NAME IN ('SYS_TABLE_DEFINITION', 'SYS_FIELD_DEFINITION', 'SYS_DYNAMIC_DATA', 'SYS_AUDIT_LOG')";
        
        List<Map<String, Object>> indexes = jdbcTemplate.queryForList(sql);
        
        // 验证至少有一些索引被创建
        assertFalse(indexes.isEmpty(), "应该创建了索引");
    }

    @Test
    void testForeignKeyConstraints() {
        // 验证外键约束是否正确创建
        String sql = "SELECT COUNT(*) FROM INFORMATION_SCHEMA.REFERENTIAL_CONSTRAINTS " +
                    "WHERE CONSTRAINT_SCHEMA = SCHEMA()";
        
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
        
        // 应该至少有2个外键约束（field_definition -> table_definition, dynamic_data -> table_definition, dynamic_data -> field_definition）
        assertTrue(count >= 2, "应该创建了外键约束");
    }

    @Test
    void testBasicInsertOperations() {
        // 测试基本的插入操作是否正常工作
        
        // 插入表定义
        String insertTableSql = "INSERT INTO sys_table_definition (table_id, table_name, display_name, description) " +
                               "VALUES ('test-table-1', 'test_table', '测试表', '这是一个测试表')";
        jdbcTemplate.update(insertTableSql);
        
        // 验证插入成功
        String countSql = "SELECT COUNT(*) FROM sys_table_definition WHERE table_id = 'test-table-1'";
        Integer count = jdbcTemplate.queryForObject(countSql, Integer.class);
        assertEquals(1, count, "表定义应该插入成功");
        
        // 插入字段定义
        String insertFieldSql = "INSERT INTO sys_field_definition (field_id, table_id, field_name, field_type) " +
                               "VALUES ('test-field-1', 'test-table-1', 'test_field', 'STRING')";
        jdbcTemplate.update(insertFieldSql);
        
        // 验证字段定义插入成功
        String fieldCountSql = "SELECT COUNT(*) FROM sys_field_definition WHERE field_id = 'test-field-1'";
        Integer fieldCount = jdbcTemplate.queryForObject(fieldCountSql, Integer.class);
        assertEquals(1, fieldCount, "字段定义应该插入成功");
        
        // 清理测试数据
        jdbcTemplate.update("DELETE FROM sys_field_definition WHERE field_id = 'test-field-1'");
        jdbcTemplate.update("DELETE FROM sys_table_definition WHERE table_id = 'test-table-1'");
    }
}