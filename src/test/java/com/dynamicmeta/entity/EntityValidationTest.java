package com.dynamicmeta.entity;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 实体类验证测试
 * 
 * 测试所有实体类的基本功能、数据类型转换逻辑和约束验证机制
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@SpringBootTest
@ActiveProfiles("test")
class EntityValidationTest {

    private Validator validator;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
        objectMapper = new ObjectMapper();
    }

    // ========== TableDefinition 测试 ==========

    @Test
    void testTableDefinitionBasicFunctionality() {
        // 测试默认构造函数
        TableDefinition table = new TableDefinition();
        assertNotNull(table);
        assertTrue(table.getIsActive());
        assertEquals("1.0", table.getVersion());
        assertNotNull(table.getCreatedAt());
        assertNotNull(table.getUpdatedAt());

        // 测试带参数构造函数
        String tableId = "table-" + UUID.randomUUID().toString();
        TableDefinition table2 = new TableDefinition(tableId, "test_table", "测试表");
        assertEquals(tableId, table2.getTableId());
        assertEquals("test_table", table2.getTableName());
        assertEquals("测试表", table2.getDisplayName());
    }

    @Test
    void testTableDefinitionBusinessMethods() {
        TableDefinition table = new TableDefinition("table-1", "test_table", "测试表");
        
        // 测试激活状态检查
        assertTrue(table.isActive());
        
        // 测试停用
        table.deactivate();
        assertFalse(table.isActive());
        
        // 测试激活
        table.activate();
        assertTrue(table.isActive());
        
        // 测试更新基本信息
        LocalDateTime beforeUpdate = table.getUpdatedAt();
        try {
            Thread.sleep(10); // 确保时间差异
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        table.updateBasicInfo("新测试表", "新描述", "新分类", "admin");
        assertEquals("新测试表", table.getDisplayName());
        assertEquals("新描述", table.getDescription());
        assertEquals("新分类", table.getCategory());
        assertEquals("admin", table.getUpdatedBy());
        assertTrue(table.getUpdatedAt().isAfter(beforeUpdate));
    }

    @Test
    void testTableDefinitionValidation() {
        TableDefinition table = new TableDefinition();
        
        // 测试必填字段验证
        Set<ConstraintViolation<TableDefinition>> violations = validator.validate(table);
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("tableId")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("tableName")));
        
        // 设置有效值
        table.setTableId("table-1");
        table.setTableName("valid_table_name");
        violations = validator.validate(table);
        assertTrue(violations.stream().noneMatch(v -> 
            v.getPropertyPath().toString().equals("tableId") || 
            v.getPropertyPath().toString().equals("tableName")));
        
        // 测试表名格式验证
        table.setTableName("123invalid"); // 不能以数字开头
        violations = validator.validate(table);
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("tableName")));
        
        table.setTableName("invalid-name"); // 不能包含连字符
        violations = validator.validate(table);
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("tableName")));
    }

    @Test
    void testTableDefinitionEqualsAndHashCode() {
        TableDefinition table1 = new TableDefinition("table-1", "test_table", "测试表");
        TableDefinition table2 = new TableDefinition("table-1", "another_table", "另一个表");
        TableDefinition table3 = new TableDefinition("table-2", "test_table", "测试表");
        
        // 相同ID的表应该相等
        assertEquals(table1, table2);
        assertEquals(table1.hashCode(), table2.hashCode());
        
        // 不同ID的表不应该相等
        assertNotEquals(table1, table3);
        assertNotEquals(table1.hashCode(), table3.hashCode());
    }

    // ========== FieldDefinition 测试 ==========

    @Test
    void testFieldDefinitionBasicFunctionality() {
        // 测试默认构造函数
        FieldDefinition field = new FieldDefinition();
        assertNotNull(field);
        assertFalse(field.getIsRequired());
        assertFalse(field.getIsUnique());
        assertEquals(0, field.getSortOrder());
        assertTrue(field.getIsActive());

        // 测试带参数构造函数
        String fieldId = "field-" + UUID.randomUUID().toString();
        FieldDefinition field2 = new FieldDefinition(fieldId, "table-1", "test_field", "STRING");
        assertEquals(fieldId, field2.getFieldId());
        assertEquals("table-1", field2.getTableId());
        assertEquals("test_field", field2.getFieldName());
        assertEquals("STRING", field2.getFieldType());
    }

    @Test
    void testFieldDefinitionFieldTypes() {
        FieldDefinition field = new FieldDefinition("field-1", "table-1", "test_field", "STRING");
        
        // 测试字段类型枚举
        assertEquals(FieldDefinition.FieldType.STRING, field.getFieldTypeEnum());
        
        // 测试设置字段类型枚举
        field.setFieldType(FieldDefinition.FieldType.INTEGER);
        assertEquals("INTEGER", field.getFieldType());
        assertEquals(FieldDefinition.FieldType.INTEGER, field.getFieldTypeEnum());
        
        // 测试所有字段类型
        for (FieldDefinition.FieldType type : FieldDefinition.FieldType.values()) {
            field.setFieldType(type);
            assertEquals(type, field.getFieldTypeEnum());
            assertEquals(type.getCode(), field.getFieldType());
        }
    }

    @Test
    void testFieldDefinitionBusinessMethods() {
        FieldDefinition field = new FieldDefinition("field-1", "table-1", "test_field", "STRING");
        
        // 测试状态检查方法
        assertTrue(field.isActive());
        assertFalse(field.isRequired());
        assertFalse(field.isUnique());
        
        // 测试更新约束
        field.updateConstraints(true, true, "default_value", "admin");
        assertTrue(field.isRequired());
        assertTrue(field.isUnique());
        assertEquals("default_value", field.getDefaultValue());
        assertEquals("admin", field.getUpdatedBy());
        
        // 测试更新类型属性
        field.updateTypeProperties(100, 10, 2, "admin");
        assertEquals(100, field.getMaxLength());
        assertEquals(10, field.getPrecision());
        assertEquals(2, field.getScale());
    }

    @Test
    void testFieldDefinitionValidation() {
        FieldDefinition field = new FieldDefinition();
        
        // 测试必填字段验证
        Set<ConstraintViolation<FieldDefinition>> violations = validator.validate(field);
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("fieldId")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("tableId")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("fieldName")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("fieldType")));
        
        // 设置有效值
        field.setFieldId("field-1");
        field.setTableId("table-1");
        field.setFieldName("valid_field_name");
        field.setFieldType("STRING");
        violations = validator.validate(field);
        assertEquals(0, violations.size());
        
        // 测试无效字段类型
        field.setFieldType("INVALID_TYPE");
        violations = validator.validate(field);
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("fieldType")));
    }

    @Test
    void testFieldDefinitionValidateDefinition() {
        FieldDefinition field = new FieldDefinition("field-1", "table-1", "test_field", "STRING");
        
        // STRING类型验证
        field.setMaxLength(100);
        assertNull(field.validateDefinition());
        
        field.setMaxLength(-1);
        assertNotNull(field.validateDefinition());
        
        // DECIMAL类型验证
        field.setFieldType("DECIMAL");
        field.setMaxLength(null);
        field.setPrecision(10);
        field.setScale(2);
        assertNull(field.validateDefinition());
        
        field.setScale(15); // 小数位数大于精度
        assertNotNull(field.validateDefinition());
        
        field.setPrecision(-1);
        assertNotNull(field.validateDefinition());
    }

    // ========== DynamicData 测试 ==========

    @Test
    void testDynamicDataBasicFunctionality() {
        // 测试默认构造函数
        DynamicData data = new DynamicData();
        assertNotNull(data);
        assertEquals(1, data.getVersion());
        assertNotNull(data.getCreatedAt());
        assertNotNull(data.getUpdatedAt());

        // 测试带参数构造函数
        String dataId = "data-" + UUID.randomUUID().toString();
        DynamicData data2 = new DynamicData(dataId, "table-1", "field-1", "record-1", "STRING");
        assertEquals(dataId, data2.getDataId());
        assertEquals("table-1", data2.getTableId());
        assertEquals("field-1", data2.getFieldId());
        assertEquals("record-1", data2.getRecordId());
        assertEquals("STRING", data2.getDataType());
    }

    @Test
    void testDynamicDataTypeConversion() {
        DynamicData data = new DynamicData("data-1", "table-1", "field-1", "record-1", "STRING");
        
        // 测试字符串类型
        data.setValue("test string", "admin");
        assertEquals("test string", data.getValue());
        assertEquals("test string", data.getStringValue());
        
        // 测试整数类型
        data.setDataType("INTEGER");
        data.setValue(123L, "admin");
        assertEquals(123L, data.getValue());
        assertEquals(new BigDecimal(123), data.getNumberValue());
        
        // 测试小数类型
        data.setDataType("DECIMAL");
        BigDecimal decimal = new BigDecimal("123.45");
        data.setValue(decimal, "admin");
        assertEquals(decimal, data.getValue());
        assertEquals(decimal, data.getNumberValue());
        
        // 测试布尔类型
        data.setDataType("BOOLEAN");
        data.setValue(true, "admin");
        assertEquals(true, data.getValue());
        assertEquals(true, data.getBooleanValue());
        
        // 测试日期时间类型
        data.setDataType("DATETIME");
        LocalDateTime now = LocalDateTime.now();
        data.setValue(now, "admin");
        assertEquals(now, data.getValue());
        assertEquals(now, data.getDateValue());
    }

    @Test
    void testDynamicDataStaticFactoryMethods() {
        // 测试字符串数据创建
        DynamicData stringData = DynamicData.createStringData("data-1", "table-1", "field-1", "record-1", "test", "admin");
        assertEquals("STRING", stringData.getDataType());
        assertEquals("test", stringData.getStringValue());
        assertEquals("admin", stringData.getCreatedBy());
        
        // 测试整数数据创建
        DynamicData intData = DynamicData.createIntegerData("data-2", "table-1", "field-2", "record-1", 123L, "admin");
        assertEquals("INTEGER", intData.getDataType());
        assertEquals(new BigDecimal(123), intData.getNumberValue());
        
        // 测试小数数据创建
        BigDecimal decimal = new BigDecimal("123.45");
        DynamicData decimalData = DynamicData.createDecimalData("data-3", "table-1", "field-3", "record-1", decimal, "admin");
        assertEquals("DECIMAL", decimalData.getDataType());
        assertEquals(decimal, decimalData.getNumberValue());
        
        // 测试布尔数据创建
        DynamicData boolData = DynamicData.createBooleanData("data-4", "table-1", "field-4", "record-1", true, "admin");
        assertEquals("BOOLEAN", boolData.getDataType());
        assertEquals(true, boolData.getBooleanValue());
        
        // 测试日期时间数据创建
        LocalDateTime now = LocalDateTime.now();
        DynamicData dateData = DynamicData.createDateTimeData("data-5", "table-1", "field-5", "record-1", now, "admin");
        assertEquals("DATETIME", dateData.getDataType());
        assertEquals(now, dateData.getDateValue());
    }

    @Test
    void testDynamicDataValueValidation() {
        // 测试字符串验证
        assertNull(DynamicData.validateValue("test", "STRING"));
        assertNull(DynamicData.validateValue(123, "STRING")); // 任何值都可以转为字符串
        
        // 测试整数验证
        assertNull(DynamicData.validateValue(123, "INTEGER"));
        assertNull(DynamicData.validateValue("123", "INTEGER"));
        assertNotNull(DynamicData.validateValue("abc", "INTEGER"));
        
        // 测试小数验证
        assertNull(DynamicData.validateValue(123.45, "DECIMAL"));
        assertNull(DynamicData.validateValue("123.45", "DECIMAL"));
        assertNotNull(DynamicData.validateValue("abc", "DECIMAL"));
        
        // 测试布尔验证
        assertNull(DynamicData.validateValue(true, "BOOLEAN"));
        assertNull(DynamicData.validateValue("true", "BOOLEAN"));
        assertNull(DynamicData.validateValue("false", "BOOLEAN"));
        assertNotNull(DynamicData.validateValue("maybe", "BOOLEAN"));
        
        // 测试日期验证
        assertNull(DynamicData.validateValue(LocalDateTime.now(), "DATETIME"));
        assertNotNull(DynamicData.validateValue("2023-01-01", "DATETIME"));
        
        // 测试null值（总是有效）
        assertNull(DynamicData.validateValue(null, "STRING"));
        assertNull(DynamicData.validateValue(null, "INTEGER"));
    }

    // ========== AuditLog 测试 ==========

    @Test
    void testAuditLogBasicFunctionality() {
        // 测试默认构造函数
        AuditLog log = new AuditLog();
        assertNotNull(log);
        assertNotNull(log.getOperationTime());

        // 测试带参数构造函数
        String auditId = "audit-" + UUID.randomUUID().toString();
        AuditLog log2 = new AuditLog(auditId, "INSERT", "admin");
        assertEquals(auditId, log2.getAuditId());
        assertEquals("INSERT", log2.getOperationType());
        assertEquals("admin", log2.getOperationUser());
        
        // 测试完整构造函数
        AuditLog log3 = new AuditLog(auditId, "table-1", "record-1", "UPDATE", "admin");
        assertEquals("table-1", log3.getTableId());
        assertEquals("record-1", log3.getRecordId());
    }

    @Test
    void testAuditLogOperationTypes() {
        AuditLog log = new AuditLog("audit-1", "INSERT", "admin");
        
        // 测试操作类型枚举
        assertEquals(AuditLog.OperationType.INSERT, log.getOperationTypeEnum());
        assertTrue(log.isInsertOperation());
        assertFalse(log.isUpdateOperation());
        assertFalse(log.isDeleteOperation());
        
        // 测试设置操作类型枚举
        log.setOperationType(AuditLog.OperationType.UPDATE);
        assertEquals("UPDATE", log.getOperationType());
        assertTrue(log.isUpdateOperation());
        
        log.setOperationType(AuditLog.OperationType.DELETE);
        assertEquals("DELETE", log.getOperationType());
        assertTrue(log.isDeleteOperation());
    }

    @Test
    void testAuditLogStaticFactoryMethods() throws Exception {
        JsonNode newValues = objectMapper.readTree("{\"name\":\"test\"}");
        JsonNode oldValues = objectMapper.readTree("{\"name\":\"old\"}");
        JsonNode changedFields = objectMapper.readTree("[\"name\"]");
        
        // 测试插入日志创建
        AuditLog insertLog = AuditLog.createInsertLog("audit-1", "table-1", "record-1", newValues, "admin");
        assertEquals("INSERT", insertLog.getOperationType());
        assertEquals(newValues, insertLog.getNewValues());
        assertNull(insertLog.getOldValues());
        
        // 测试更新日志创建
        AuditLog updateLog = AuditLog.createUpdateLog("audit-2", "table-1", "record-1", oldValues, newValues, changedFields, "admin");
        assertEquals("UPDATE", updateLog.getOperationType());
        assertEquals(oldValues, updateLog.getOldValues());
        assertEquals(newValues, updateLog.getNewValues());
        assertEquals(changedFields, updateLog.getChangedFields());
        
        // 测试删除日志创建
        AuditLog deleteLog = AuditLog.createDeleteLog("audit-3", "table-1", "record-1", oldValues, "admin");
        assertEquals("DELETE", deleteLog.getOperationType());
        assertEquals(oldValues, deleteLog.getOldValues());
        assertNull(deleteLog.getNewValues());
        
        // 测试表级日志创建
        AuditLog tableLog = AuditLog.createTableLog("audit-4", "table-1", AuditLog.OperationType.DELETE, oldValues, null, "admin");
        assertEquals("DELETE", tableLog.getOperationType());
        assertEquals("table-1", tableLog.getTableId());
        assertNull(tableLog.getRecordId());
        assertTrue(tableLog.isTableLevelOperation());
        
        // 测试系统级日志创建
        JsonNode description = objectMapper.readTree("{\"action\":\"system_backup\"}");
        AuditLog systemLog = AuditLog.createSystemLog("audit-5", AuditLog.OperationType.INSERT, description, "system");
        assertNull(systemLog.getTableId());
        assertNull(systemLog.getRecordId());
        assertEquals(description, systemLog.getNewValues());
    }

    @Test
    void testAuditLogValidation() {
        AuditLog log = new AuditLog();
        
        // 测试必填字段验证
        Set<ConstraintViolation<AuditLog>> violations = validator.validate(log);
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("auditId")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("operationType")));
        
        // 设置有效值
        log.setAuditId("audit-1");
        log.setOperationType("INSERT");
        violations = validator.validate(log);
        assertTrue(violations.stream().noneMatch(v -> 
            v.getPropertyPath().toString().equals("auditId") || 
            v.getPropertyPath().toString().equals("operationType")));
        
        // 测试无效操作类型
        log.setOperationType("INVALID_TYPE");
        violations = validator.validate(log);
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("operationType")));
    }

    @Test
    void testAuditLogValidateLog() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode values = mapper.readTree("{\"test\":\"value\"}");
        
        // 测试插入操作验证
        AuditLog insertLog = AuditLog.createInsertLog("audit-1", "table-1", "record-1", values, "admin");
        assertNull(insertLog.validateLog());
        
        insertLog.setNewValues(null);
        assertNotNull(insertLog.validateLog());
        
        // 测试更新操作验证
        AuditLog updateLog = AuditLog.createUpdateLog("audit-2", "table-1", "record-1", values, values, null, "admin");
        assertNull(updateLog.validateLog());
        
        updateLog.setOldValues(null);
        assertNotNull(updateLog.validateLog());
        
        // 测试删除操作验证
        AuditLog deleteLog = AuditLog.createDeleteLog("audit-3", "table-1", "record-1", values, "admin");
        assertNull(deleteLog.validateLog());
        
        deleteLog.setOldValues(null);
        assertNotNull(deleteLog.validateLog());
        
        // 测试无效操作类型
        AuditLog invalidLog = new AuditLog("audit-4", "INVALID", "admin");
        assertNotNull(invalidLog.validateLog());
    }

    @Test
    void testAuditLogLevelOperations() {
        // 测试记录级操作
        AuditLog recordLog = new AuditLog("audit-1", "table-1", "record-1", "INSERT", "admin");
        assertTrue(recordLog.isRecordLevelOperation());
        assertFalse(recordLog.isTableLevelOperation());
        
        // 测试表级操作
        AuditLog tableLog = new AuditLog("audit-2", "table-1", null, "DELETE", "admin");
        assertTrue(tableLog.isTableLevelOperation());
        assertFalse(tableLog.isRecordLevelOperation());
        
        // 测试空记录ID的情况
        AuditLog emptyRecordLog = new AuditLog("audit-3", "table-1", "", "UPDATE", "admin");
        assertTrue(emptyRecordLog.isTableLevelOperation());
        assertFalse(emptyRecordLog.isRecordLevelOperation());
    }

    @Test
    void testEntityToStringMethods() {
        // 测试所有实体类的toString方法不会抛出异常
        TableDefinition table = new TableDefinition("table-1", "test_table", "测试表");
        assertNotNull(table.toString());
        assertTrue(table.toString().contains("table-1"));
        
        FieldDefinition field = new FieldDefinition("field-1", "table-1", "test_field", "STRING");
        assertNotNull(field.toString());
        assertTrue(field.toString().contains("field-1"));
        
        DynamicData data = new DynamicData("data-1", "table-1", "field-1", "record-1", "STRING");
        assertNotNull(data.toString());
        assertTrue(data.toString().contains("data-1"));
        
        AuditLog log = new AuditLog("audit-1", "INSERT", "admin");
        assertNotNull(log.toString());
        assertTrue(log.toString().contains("audit-1"));
    }
}