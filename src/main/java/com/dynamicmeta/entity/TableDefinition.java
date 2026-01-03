package com.dynamicmeta.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 表定义实体类
 * 
 * 用于存储动态表的元数据信息，包括表名、显示名称、描述、分类等基本信息，
 * 以及扩展属性用于存储额外的配置信息。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
public class TableDefinition {

    /**
     * 表ID - 主键
     */
    private String tableId;

    /**
     * 表名 - 唯一标识
     */
    private String tableName;

    /**
     * 显示名称
     */
    private String displayName;

    /**
     * 表描述
     */
    private String description;

    /**
     * 表分类
     */
    private String category;

    /**
     * 是否激活
     */
    private Boolean isActive;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    /**
     * 更新人
     */
    private String updatedBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    /**
     * 版本号 - 用于乐观锁
     */
    private Long version;

    /**
     * 扩展属性 - 存储额外的配置信息
     */
    private Map<String, Object> extendedProperties;

    // 构造函数
    public TableDefinition() {
        this.isActive = true;
        this.version = 0L;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public TableDefinition(String tableName, String displayName) {
        this();
        this.tableName = tableName;
        this.displayName = displayName;
    }

    // Getter和Setter方法
    public String getTableId() {
        return tableId;
    }

    public void setTableId(String tableId) {
        this.tableId = tableId;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Map<String, Object> getExtendedProperties() {
        return extendedProperties;
    }

    public void setExtendedProperties(Map<String, Object> extendedProperties) {
        this.extendedProperties = extendedProperties;
    }

    // 业务方法
    
    /**
     * 检查表是否激活
     * 
     * @return true如果表处于激活状态
     */
    public boolean isActive() {
        return Boolean.TRUE.equals(this.isActive);
    }

    /**
     * 激活表
     */
    public void activate() {
        this.isActive = true;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 停用表
     */
    public void deactivate() {
        this.isActive = false;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 更新表信息
     * 
     * @param displayName 显示名称
     * @param description 描述
     * @param category 分类
     * @param updatedBy 更新人
     */
    public void updateInfo(String displayName, String description, String category, String updatedBy) {
        this.displayName = displayName;
        this.description = description;
        this.category = category;
        this.updatedBy = updatedBy;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 设置扩展属性
     * 
     * @param key 属性键
     * @param value 属性值
     */
    public void setExtendedProperty(String key, Object value) {
        if (this.extendedProperties == null) {
            this.extendedProperties = new java.util.HashMap<>();
        }
        this.extendedProperties.put(key, value);
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 获取扩展属性
     * 
     * @param key 属性键
     * @return 属性值
     */
    public Object getExtendedProperty(String key) {
        return this.extendedProperties != null ? this.extendedProperties.get(key) : null;
    }

    /**
     * 移除扩展属性
     * 
     * @param key 属性键
     * @return 被移除的属性值
     */
    public Object removeExtendedProperty(String key) {
        if (this.extendedProperties != null) {
            Object removed = this.extendedProperties.remove(key);
            if (removed != null) {
                this.updatedAt = LocalDateTime.now();
            }
            return removed;
        }
        return null;
    }

    @Override
    public String toString() {
        return "TableDefinition{" +
                "tableId='" + tableId + '\'' +
                ", tableName='" + tableName + '\'' +
                ", displayName='" + displayName + '\'' +
                ", description='" + description + '\'' +
                ", category='" + category + '\'' +
                ", isActive=" + isActive +
                ", createdBy='" + createdBy + '\'' +
                ", createdAt=" + createdAt +
                ", updatedBy='" + updatedBy + '\'' +
                ", updatedAt=" + updatedAt +
                ", version=" + version +
                ", extendedProperties=" + extendedProperties +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        TableDefinition that = (TableDefinition) o;

        return tableId != null ? tableId.equals(that.tableId) : that.tableId == null;
    }

    @Override
    public int hashCode() {
        return tableId != null ? tableId.hashCode() : 0;
    }
}