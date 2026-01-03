package com.dynamicmeta.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 审计日志实体类
 * 
 * 用于记录系统中所有数据变更操作的审计信息，包括操作类型、操作前后的数据状态、
 * 操作用户、操作时间等关键信息。支持数据恢复和合规性检查，为系统提供完整的
 * 数据变更追踪能力。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuditLog {

    /**
     * 审计ID - 主键，全局唯一标识符
     */
    @NotBlank(message = "审计ID不能为空")
    @Size(max = 64, message = "审计ID长度不能超过64个字符")
    private String auditId;

    /**
     * 表ID - 关联到表定义，可为空（用于系统级操作）
     */
    @Size(max = 64, message = "表ID长度不能超过64个字符")
    private String tableId;

    /**
     * 记录ID - 业务记录标识，可为空（用于表级操作）
     */
    @Size(max = 64, message = "记录ID长度不能超过64个字符")
    private String recordId;

    /**
     * 操作类型 - 数据变更操作的类型
     */
    @NotBlank(message = "操作类型不能为空")
    @Pattern(regexp = "^(INSERT|UPDATE|DELETE)$", 
             message = "操作类型必须是：INSERT, UPDATE, DELETE 中的一种")
    private String operationType;

    /**
     * 操作前的数据值 - JSON格式存储
     */
    private JsonNode oldValues;

    /**
     * 操作后的数据值 - JSON格式存储
     */
    private JsonNode newValues;

    /**
     * 变更字段列表 - JSON格式存储变更的字段名称
     */
    private JsonNode changedFields;

    /**
     * 操作用户 - 执行操作的用户标识
     */
    @Size(max = 64, message = "操作用户长度不能超过64个字符")
    private String operationUser;

    /**
     * 操作时间 - 操作发生的时间戳
     */
    @NotNull(message = "操作时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime operationTime;

    /**
     * 客户端IP地址 - 记录操作来源的IP地址
     */
    @Size(max = 45, message = "客户端IP长度不能超过45个字符")
    private String clientIp;

    /**
     * 用户代理 - 记录客户端的User-Agent信息
     */
    private String userAgent;

    /**
     * 操作类型枚举
     */
    public enum OperationType {
        INSERT("INSERT", "新增"),
        UPDATE("UPDATE", "更新"),
        DELETE("DELETE", "删除");

        private final String code;
        private final String description;

        OperationType(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }

        public static OperationType fromCode(String code) {
            for (OperationType type : values()) {
                if (type.code.equals(code)) {
                    return type;
                }
            }
            throw new IllegalArgumentException("未知的操作类型: " + code);
        }
    }

    /**
     * 默认构造函数
     */
    public AuditLog() {
        this.operationTime = LocalDateTime.now();
    }

    /**
     * 构造函数 - 创建新的审计日志
     * 
     * @param auditId 审计ID
     * @param operationType 操作类型
     * @param operationUser 操作用户
     */
    public AuditLog(String auditId, String operationType, String operationUser) {
        this();
        this.auditId = auditId;
        this.operationType = operationType;
        this.operationUser = operationUser;
    }

    /**
     * 构造函数 - 创建完整的审计日志
     * 
     * @param auditId 审计ID
     * @param tableId 表ID
     * @param recordId 记录ID
     * @param operationType 操作类型
     * @param operationUser 操作用户
     */
    public AuditLog(String auditId, String tableId, String recordId, String operationType, String operationUser) {
        this();
        this.auditId = auditId;
        this.tableId = tableId;
        this.recordId = recordId;
        this.operationType = operationType;
        this.operationUser = operationUser;
    }

    // Getter和Setter方法

    public String getAuditId() {
        return auditId;
    }

    public void setAuditId(String auditId) {
        this.auditId = auditId;
    }

    public String getTableId() {
        return tableId;
    }

    public void setTableId(String tableId) {
        this.tableId = tableId;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }

    public JsonNode getOldValues() {
        return oldValues;
    }

    public void setOldValues(JsonNode oldValues) {
        this.oldValues = oldValues;
    }

    public JsonNode getNewValues() {
        return newValues;
    }

    public void setNewValues(JsonNode newValues) {
        this.newValues = newValues;
    }

    public JsonNode getChangedFields() {
        return changedFields;
    }

    public void setChangedFields(JsonNode changedFields) {
        this.changedFields = changedFields;
    }

    public String getOperationUser() {
        return operationUser;
    }

    public void setOperationUser(String operationUser) {
        this.operationUser = operationUser;
    }

    public LocalDateTime getOperationTime() {
        return operationTime;
    }

    public void setOperationTime(LocalDateTime operationTime) {
        this.operationTime = operationTime;
    }

    public String getClientIp() {
        return clientIp;
    }

    public void setClientIp(String clientIp) {
        this.clientIp = clientIp;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    // 业务方法

    /**
     * 获取操作类型枚举
     * 
     * @return 操作类型枚举
     */
    public OperationType getOperationTypeEnum() {
        return OperationType.fromCode(this.operationType);
    }

    /**
     * 设置操作类型
     * 
     * @param operationType 操作类型枚举
     */
    public void setOperationType(OperationType operationType) {
        this.operationType = operationType.getCode();
    }

    /**
     * 检查是否为插入操作
     * 
     * @return true如果是插入操作，否则false
     */
    public boolean isInsertOperation() {
        return OperationType.INSERT.getCode().equals(this.operationType);
    }

    /**
     * 检查是否为更新操作
     * 
     * @return true如果是更新操作，否则false
     */
    public boolean isUpdateOperation() {
        return OperationType.UPDATE.getCode().equals(this.operationType);
    }

    /**
     * 检查是否为删除操作
     * 
     * @return true如果是删除操作，否则false
     */
    public boolean isDeleteOperation() {
        return OperationType.DELETE.getCode().equals(this.operationType);
    }

    /**
     * 检查是否为表级操作（没有具体的记录ID）
     * 
     * @return true如果是表级操作，否则false
     */
    public boolean isTableLevelOperation() {
        return recordId == null || recordId.trim().isEmpty();
    }

    /**
     * 检查是否为记录级操作（有具体的记录ID）
     * 
     * @return true如果是记录级操作，否则false
     */
    public boolean isRecordLevelOperation() {
        return recordId != null && !recordId.trim().isEmpty();
    }

    /**
     * 设置客户端信息
     * 
     * @param clientIp 客户端IP地址
     * @param userAgent 用户代理字符串
     */
    public void setClientInfo(String clientIp, String userAgent) {
        this.clientIp = clientIp;
        this.userAgent = userAgent;
    }

    /**
     * 创建插入操作的审计日志
     * 
     * @param auditId 审计ID
     * @param tableId 表ID
     * @param recordId 记录ID
     * @param newValues 新数据值
     * @param operationUser 操作用户
     * @return 审计日志实例
     */
    public static AuditLog createInsertLog(String auditId, String tableId, String recordId, 
                                         JsonNode newValues, String operationUser) {
        AuditLog log = new AuditLog(auditId, tableId, recordId, OperationType.INSERT.getCode(), operationUser);
        log.setNewValues(newValues);
        return log;
    }

    /**
     * 创建更新操作的审计日志
     * 
     * @param auditId 审计ID
     * @param tableId 表ID
     * @param recordId 记录ID
     * @param oldValues 原数据值
     * @param newValues 新数据值
     * @param changedFields 变更字段列表
     * @param operationUser 操作用户
     * @return 审计日志实例
     */
    public static AuditLog createUpdateLog(String auditId, String tableId, String recordId, 
                                         JsonNode oldValues, JsonNode newValues, JsonNode changedFields, 
                                         String operationUser) {
        AuditLog log = new AuditLog(auditId, tableId, recordId, OperationType.UPDATE.getCode(), operationUser);
        log.setOldValues(oldValues);
        log.setNewValues(newValues);
        log.setChangedFields(changedFields);
        return log;
    }

    /**
     * 创建删除操作的审计日志
     * 
     * @param auditId 审计ID
     * @param tableId 表ID
     * @param recordId 记录ID
     * @param oldValues 原数据值
     * @param operationUser 操作用户
     * @return 审计日志实例
     */
    public static AuditLog createDeleteLog(String auditId, String tableId, String recordId, 
                                         JsonNode oldValues, String operationUser) {
        AuditLog log = new AuditLog(auditId, tableId, recordId, OperationType.DELETE.getCode(), operationUser);
        log.setOldValues(oldValues);
        return log;
    }

    /**
     * 创建表级操作的审计日志
     * 
     * @param auditId 审计ID
     * @param tableId 表ID
     * @param operationType 操作类型
     * @param oldValues 原数据值
     * @param newValues 新数据值
     * @param operationUser 操作用户
     * @return 审计日志实例
     */
    public static AuditLog createTableLog(String auditId, String tableId, OperationType operationType, 
                                        JsonNode oldValues, JsonNode newValues, String operationUser) {
        AuditLog log = new AuditLog(auditId, operationType.getCode(), operationUser);
        log.setTableId(tableId);
        log.setOldValues(oldValues);
        log.setNewValues(newValues);
        return log;
    }

    /**
     * 创建系统级操作的审计日志
     * 
     * @param auditId 审计ID
     * @param operationType 操作类型
     * @param description 操作描述（存储在newValues中）
     * @param operationUser 操作用户
     * @return 审计日志实例
     */
    public static AuditLog createSystemLog(String auditId, OperationType operationType, 
                                         JsonNode description, String operationUser) {
        AuditLog log = new AuditLog(auditId, operationType.getCode(), operationUser);
        log.setNewValues(description);
        return log;
    }

    /**
     * 验证审计日志的完整性
     * 
     * @return 验证结果消息，null表示验证通过
     */
    public String validateLog() {
        if (auditId == null || auditId.trim().isEmpty()) {
            return "审计ID不能为空";
        }
        
        if (operationType == null || operationType.trim().isEmpty()) {
            return "操作类型不能为空";
        }
        
        try {
            OperationType.fromCode(operationType);
        } catch (IllegalArgumentException e) {
            return "无效的操作类型: " + operationType;
        }
        
        if (operationTime == null) {
            return "操作时间不能为空";
        }
        
        // 根据操作类型验证必要的数据
        OperationType type = getOperationTypeEnum();
        switch (type) {
            case INSERT:
                if (newValues == null) {
                    return "插入操作必须包含新数据值";
                }
                break;
            case UPDATE:
                if (oldValues == null || newValues == null) {
                    return "更新操作必须包含原数据值和新数据值";
                }
                break;
            case DELETE:
                if (oldValues == null) {
                    return "删除操作必须包含原数据值";
                }
                break;
        }
        
        return null; // 验证通过
    }

    // Object方法重写

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AuditLog auditLog = (AuditLog) o;
        return Objects.equals(auditId, auditLog.auditId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(auditId);
    }

    @Override
    public String toString() {
        return "AuditLog{" +
                "auditId='" + auditId + '\'' +
                ", tableId='" + tableId + '\'' +
                ", recordId='" + recordId + '\'' +
                ", operationType='" + operationType + '\'' +
                ", operationUser='" + operationUser + '\'' +
                ", operationTime=" + operationTime +
                ", clientIp='" + clientIp + '\'' +
                ", hasOldValues=" + (oldValues != null) +
                ", hasNewValues=" + (newValues != null) +
                ", hasChangedFields=" + (changedFields != null) +
                '}';
    }
}