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
 * 字段定义实体类
 * 
 * 用于存储动态表字段的元数据定义，包括字段的基本信息、数据类型、约束条件、验证规则等。
 * 支持多种数据类型和丰富的字段约束配置，为动态数据管理提供完整的字段级别控制。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FieldDefinition {

    /**
     * 字段ID - 主键，全局唯一标识符
     */
    @NotBlank(message = "字段ID不能为空")
    @Size(max = 64, message = "字段ID长度不能超过64个字符")
    private String fieldId;

    /**
     * 所属表ID - 外键，关联到表定义
     */
    @NotBlank(message = "表ID不能为空")
    @Size(max = 64, message = "表ID长度不能超过64个字符")
    private String tableId;

    /**
     * 字段名 - 业务字段名，在同一表内必须唯一
     */
    @NotBlank(message = "字段名不能为空")
    @Size(max = 100, message = "字段名长度不能超过100个字符")
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9_]*$", message = "字段名必须以字母开头，只能包含字母、数字和下划线")
    private String fieldName;

    /**
     * 显示名称 - 用于界面显示的友好名称
     */
    @Size(max = 200, message = "显示名称长度不能超过200个字符")
    private String displayName;

    /**
     * 字段类型 - 数据类型枚举值
     */
    @NotBlank(message = "字段类型不能为空")
    @Pattern(regexp = "^(STRING|INTEGER|DECIMAL|BOOLEAN|DATE|DATETIME|JSON)$", 
             message = "字段类型必须是：STRING, INTEGER, DECIMAL, BOOLEAN, DATE, DATETIME, JSON 中的一种")
    private String fieldType;

    /**
     * 最大长度 - 用于字符串类型字段的长度限制
     */
    private Integer maxLength;

    /**
     * 精度 - 用于数值类型字段的总位数
     */
    private Integer precision;

    /**
     * 小数位数 - 用于DECIMAL类型字段的小数位数
     */
    private Integer scale;

    /**
     * 是否必填 - 控制字段的必填约束
     */
    @NotNull(message = "必填状态不能为空")
    private Boolean isRequired;

    /**
     * 是否唯一 - 控制字段的唯一性约束
     */
    @NotNull(message = "唯一性状态不能为空")
    private Boolean isUnique;

    /**
     * 默认值 - 字段的默认值，以字符串形式存储
     */
    private String defaultValue;

    /**
     * 验证规则 - 自定义验证规则，JSON格式存储
     */
    private JsonNode validationRules;

    /**
     * 排序顺序 - 用于控制字段在界面中的显示顺序
     */
    @NotNull(message = "排序顺序不能为空")
    private Integer sortOrder;

    /**
     * 是否激活 - 控制字段的启用状态
     */
    @NotNull(message = "激活状态不能为空")
    private Boolean isActive;

    /**
     * 创建人 - 记录创建该字段定义的用户
     */
    @Size(max = 64, message = "创建人长度不能超过64个字符")
    private String createdBy;

    /**
     * 创建时间 - 字段定义的创建时间戳
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    /**
     * 更新人 - 记录最后更新该字段定义的用户
     */
    @Size(max = 64, message = "更新人长度不能超过64个字符")
    private String updatedBy;

    /**
     * 更新时间 - 字段定义的最后更新时间戳
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    /**
     * 字段类型枚举
     */
    public enum FieldType {
        STRING("STRING", "字符串"),
        INTEGER("INTEGER", "整数"),
        DECIMAL("DECIMAL", "小数"),
        BOOLEAN("BOOLEAN", "布尔值"),
        DATE("DATE", "日期"),
        DATETIME("DATETIME", "日期时间"),
        JSON("JSON", "JSON对象");

        private final String code;
        private final String description;

        FieldType(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }

        public static FieldType fromCode(String code) {
            for (FieldType type : values()) {
                if (type.code.equals(code)) {
                    return type;
                }
            }
            throw new IllegalArgumentException("未知的字段类型: " + code);
        }
    }

    /**
     * 默认构造函数
     */
    public FieldDefinition() {
        this.isRequired = false;
        this.isUnique = false;
        this.sortOrder = 0;
        this.isActive = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 构造函数 - 创建新的字段定义
     * 
     * @param fieldId 字段ID
     * @param tableId 表ID
     * @param fieldName 字段名
     * @param fieldType 字段类型
     */
    public FieldDefinition(String fieldId, String tableId, String fieldName, String fieldType) {
        this();
        this.fieldId = fieldId;
        this.tableId = tableId;
        this.fieldName = fieldName;
        this.fieldType = fieldType;
    }

    // Getter和Setter方法

    public String getFieldId() {
        return fieldId;
    }

    public void setFieldId(String fieldId) {
        this.fieldId = fieldId;
    }

    public String getTableId() {
        return tableId;
    }

    public void setTableId(String tableId) {
        this.tableId = tableId;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getFieldType() {
        return fieldType;
    }

    public void setFieldType(String fieldType) {
        this.fieldType = fieldType;
    }

    public Integer getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(Integer maxLength) {
        this.maxLength = maxLength;
    }

    public Integer getPrecision() {
        return precision;
    }

    public void setPrecision(Integer precision) {
        this.precision = precision;
    }

    public Integer getScale() {
        return scale;
    }

    public void setScale(Integer scale) {
        this.scale = scale;
    }

    public Boolean getIsRequired() {
        return isRequired;
    }

    public void setIsRequired(Boolean isRequired) {
        this.isRequired = isRequired;
    }

    public Boolean getIsUnique() {
        return isUnique;
    }

    public void setIsUnique(Boolean isUnique) {
        this.isUnique = isUnique;
    }

    public String getDefaultValue() {
        return defaultValue;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public JsonNode getValidationRules() {
        return validationRules;
    }

    public void setValidationRules(JsonNode validationRules) {
        this.validationRules = validationRules;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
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

    // 业务方法

    /**
     * 检查字段是否处于激活状态
     * 
     * @return true如果字段处于激活状态，否则false
     */
    public boolean isActive() {
        return Boolean.TRUE.equals(this.isActive);
    }

    /**
     * 检查字段是否为必填字段
     * 
     * @return true如果字段为必填，否则false
     */
    public boolean isRequired() {
        return Boolean.TRUE.equals(this.isRequired);
    }

    /**
     * 检查字段是否需要唯一性约束
     * 
     * @return true如果字段需要唯一性约束，否则false
     */
    public boolean isUnique() {
        return Boolean.TRUE.equals(this.isUnique);
    }

    /**
     * 获取字段类型枚举
     * 
     * @return 字段类型枚举
     */
    public FieldType getFieldTypeEnum() {
        return FieldType.fromCode(this.fieldType);
    }

    /**
     * 设置字段类型
     * 
     * @param fieldType 字段类型枚举
     */
    public void setFieldType(FieldType fieldType) {
        this.fieldType = fieldType.getCode();
    }

    /**
     * 激活字段
     */
    public void activate() {
        this.isActive = true;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 停用字段
     */
    public void deactivate() {
        this.isActive = false;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 更新字段的基本信息
     * 
     * @param displayName 新的显示名称
     * @param updatedBy 更新人
     */
    public void updateBasicInfo(String displayName, String updatedBy) {
        if (displayName != null) {
            this.displayName = displayName;
        }
        this.updatedBy = updatedBy;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 更新字段约束
     * 
     * @param isRequired 是否必填
     * @param isUnique 是否唯一
     * @param defaultValue 默认值
     * @param updatedBy 更新人
     */
    public void updateConstraints(Boolean isRequired, Boolean isUnique, String defaultValue, String updatedBy) {
        if (isRequired != null) {
            this.isRequired = isRequired;
        }
        if (isUnique != null) {
            this.isUnique = isUnique;
        }
        if (defaultValue != null) {
            this.defaultValue = defaultValue;
        }
        this.updatedBy = updatedBy;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 更新字段类型相关属性
     * 
     * @param maxLength 最大长度
     * @param precision 精度
     * @param scale 小数位数
     * @param updatedBy 更新人
     */
    public void updateTypeProperties(Integer maxLength, Integer precision, Integer scale, String updatedBy) {
        this.maxLength = maxLength;
        this.precision = precision;
        this.scale = scale;
        this.updatedBy = updatedBy;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 更新验证规则
     * 
     * @param validationRules 验证规则JSON
     * @param updatedBy 更新人
     */
    public void updateValidationRules(JsonNode validationRules, String updatedBy) {
        this.validationRules = validationRules;
        this.updatedBy = updatedBy;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 更新排序顺序
     * 
     * @param sortOrder 新的排序顺序
     * @param updatedBy 更新人
     */
    public void updateSortOrder(Integer sortOrder, String updatedBy) {
        this.sortOrder = sortOrder;
        this.updatedBy = updatedBy;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 验证字段定义的完整性
     * 
     * @return 验证结果消息，null表示验证通过
     */
    public String validateDefinition() {
        FieldType type = getFieldTypeEnum();
        
        switch (type) {
            case STRING:
                if (maxLength != null && maxLength <= 0) {
                    return "字符串类型的最大长度必须大于0";
                }
                break;
            case DECIMAL:
                if (precision != null && precision <= 0) {
                    return "DECIMAL类型的精度必须大于0";
                }
                if (scale != null && scale < 0) {
                    return "DECIMAL类型的小数位数不能为负数";
                }
                if (precision != null && scale != null && scale > precision) {
                    return "DECIMAL类型的小数位数不能大于精度";
                }
                break;
            case INTEGER:
                if (precision != null && precision <= 0) {
                    return "INTEGER类型的精度必须大于0";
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
        FieldDefinition that = (FieldDefinition) o;
        return Objects.equals(fieldId, that.fieldId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fieldId);
    }

    @Override
    public String toString() {
        return "FieldDefinition{" +
                "fieldId='" + fieldId + '\'' +
                ", tableId='" + tableId + '\'' +
                ", fieldName='" + fieldName + '\'' +
                ", displayName='" + displayName + '\'' +
                ", fieldType='" + fieldType + '\'' +
                ", maxLength=" + maxLength +
                ", precision=" + precision +
                ", scale=" + scale +
                ", isRequired=" + isRequired +
                ", isUnique=" + isUnique +
                ", defaultValue='" + defaultValue + '\'' +
                ", sortOrder=" + sortOrder +
                ", isActive=" + isActive +
                ", createdBy='" + createdBy + '\'' +
                ", createdAt=" + createdAt +
                ", updatedBy='" + updatedBy + '\'' +
                ", updatedAt=" + updatedAt +
                '}';
    }
}