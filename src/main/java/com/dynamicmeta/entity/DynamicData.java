package com.dynamicmeta.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 通用动态数据实体类
 * 
 * 用于存储所有动态表的实际数据，采用EAV（Entity-Attribute-Value）模式设计。
 * 支持多种数据类型的统一存储，通过不同的值字段来适配不同的数据类型。
 * 每个数据记录对应一个字段的一个值，通过record_id来关联同一条业务记录的多个字段。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DynamicData {

    /**
     * 数据ID - 主键，全局唯一标识符
     */
    @NotBlank(message = "数据ID不能为空")
    @Size(max = 64, message = "数据ID长度不能超过64个字符")
    private String dataId;

    /**
     * 表ID - 外键，关联到表定义
     */
    @NotBlank(message = "表ID不能为空")
    @Size(max = 64, message = "表ID长度不能超过64个字符")
    private String tableId;

    /**
     * 字段ID - 外键，关联到字段定义
     */
    @NotBlank(message = "字段ID不能为空")
    @Size(max = 64, message = "字段ID长度不能超过64个字符")
    private String fieldId;

    /**
     * 记录ID - 业务记录标识，同一条业务记录的多个字段共享此ID
     */
    @NotBlank(message = "记录ID不能为空")
    @Size(max = 64, message = "记录ID长度不能超过64个字符")
    private String recordId;

    /**
     * 字符串值 - 存储STRING类型的数据
     */
    private String stringValue;

    /**
     * 数值 - 存储INTEGER和DECIMAL类型的数据
     */
    private BigDecimal numberValue;

    /**
     * 日期值 - 存储DATE和DATETIME类型的数据
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateValue;

    /**
     * 布尔值 - 存储BOOLEAN类型的数据
     */
    private Boolean booleanValue;

    /**
     * JSON值 - 存储JSON类型的复杂数据
     */
    private JsonNode jsonValue;

    /**
     * 数据类型 - 标识当前数据的实际类型
     */
    @NotBlank(message = "数据类型不能为空")
    @Pattern(regexp = "^(STRING|INTEGER|DECIMAL|BOOLEAN|DATE|DATETIME|JSON)$", 
             message = "数据类型必须是：STRING, INTEGER, DECIMAL, BOOLEAN, DATE, DATETIME, JSON 中的一种")
    private String dataType;

    /**
     * 版本号 - 用于乐观锁控制
     */
    @NotNull(message = "版本号不能为空")
    private Integer version;

    /**
     * 创建人 - 记录创建该数据的用户
     */
    @Size(max = 64, message = "创建人长度不能超过64个字符")
    private String createdBy;

    /**
     * 创建时间 - 数据的创建时间戳
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    /**
     * 更新人 - 记录最后更新该数据的用户
     */
    @Size(max = 64, message = "更新人长度不能超过64个字符")
    private String updatedBy;

    /**
     * 更新时间 - 数据的最后更新时间戳
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    /**
     * 数据类型枚举
     */
    public enum DataType {
        STRING("STRING", "字符串"),
        INTEGER("INTEGER", "整数"),
        DECIMAL("DECIMAL", "小数"),
        BOOLEAN("BOOLEAN", "布尔值"),
        DATE("DATE", "日期"),
        DATETIME("DATETIME", "日期时间"),
        JSON("JSON", "JSON对象");

        private final String code;
        private final String description;

        DataType(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }

        public static DataType fromCode(String code) {
            for (DataType type : values()) {
                if (type.code.equals(code)) {
                    return type;
                }
            }
            throw new IllegalArgumentException("未知的数据类型: " + code);
        }
    }

    /**
     * 默认构造函数
     */
    public DynamicData() {
        this.version = 1;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * 构造函数 - 创建新的动态数据
     * 
     * @param dataId 数据ID
     * @param tableId 表ID
     * @param fieldId 字段ID
     * @param recordId 记录ID
     * @param dataType 数据类型
     */
    public DynamicData(String dataId, String tableId, String fieldId, String recordId, String dataType) {
        this();
        this.dataId = dataId;
        this.tableId = tableId;
        this.fieldId = fieldId;
        this.recordId = recordId;
        this.dataType = dataType;
    }

    // Getter和Setter方法

    public String getDataId() {
        return dataId;
    }

    public void setDataId(String dataId) {
        this.dataId = dataId;
    }

    public String getTableId() {
        return tableId;
    }

    public void setTableId(String tableId) {
        this.tableId = tableId;
    }

    public String getFieldId() {
        return fieldId;
    }

    public void setFieldId(String fieldId) {
        this.fieldId = fieldId;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getStringValue() {
        return stringValue;
    }

    public void setStringValue(String stringValue) {
        this.stringValue = stringValue;
    }

    public BigDecimal getNumberValue() {
        return numberValue;
    }

    public void setNumberValue(BigDecimal numberValue) {
        this.numberValue = numberValue;
    }

    public LocalDateTime getDateValue() {
        return dateValue;
    }

    public void setDateValue(LocalDateTime dateValue) {
        this.dateValue = dateValue;
    }

    public Boolean getBooleanValue() {
        return booleanValue;
    }

    public void setBooleanValue(Boolean booleanValue) {
        this.booleanValue = booleanValue;
    }

    public JsonNode getJsonValue() {
        return jsonValue;
    }

    public void setJsonValue(JsonNode jsonValue) {
        this.jsonValue = jsonValue;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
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
     * 获取数据类型枚举
     * 
     * @return 数据类型枚举
     */
    public DataType getDataTypeEnum() {
        return DataType.fromCode(this.dataType);
    }

    /**
     * 设置数据类型
     * 
     * @param dataType 数据类型枚举
     */
    public void setDataType(DataType dataType) {
        this.dataType = dataType.getCode();
    }

    /**
     * 获取实际的数据值（根据数据类型返回对应的值）
     * 
     * @return 实际的数据值
     */
    public Object getValue() {
        DataType type = getDataTypeEnum();
        switch (type) {
            case STRING:
                return stringValue;
            case INTEGER:
                return numberValue != null ? numberValue.longValue() : null;
            case DECIMAL:
                return numberValue;
            case BOOLEAN:
                return booleanValue;
            case DATE:
            case DATETIME:
                return dateValue;
            case JSON:
                return jsonValue;
            default:
                return null;
        }
    }

    /**
     * 设置数据值（根据数据类型设置到对应的字段）
     * 
     * @param value 要设置的值
     * @param updatedBy 更新人
     */
    public void setValue(Object value, String updatedBy) {
        // 清空所有值字段
        clearAllValues();
        
        if (value == null) {
            this.updatedBy = updatedBy;
            this.updatedAt = LocalDateTime.now();
            this.version++;
            return;
        }

        DataType type = getDataTypeEnum();
        switch (type) {
            case STRING:
                this.stringValue = value.toString();
                break;
            case INTEGER:
                if (value instanceof Number) {
                    this.numberValue = new BigDecimal(((Number) value).longValue());
                } else {
                    this.numberValue = new BigDecimal(value.toString());
                }
                break;
            case DECIMAL:
                if (value instanceof BigDecimal) {
                    this.numberValue = (BigDecimal) value;
                } else if (value instanceof Number) {
                    this.numberValue = new BigDecimal(value.toString());
                } else {
                    this.numberValue = new BigDecimal(value.toString());
                }
                break;
            case BOOLEAN:
                if (value instanceof Boolean) {
                    this.booleanValue = (Boolean) value;
                } else {
                    this.booleanValue = Boolean.parseBoolean(value.toString());
                }
                break;
            case DATE:
            case DATETIME:
                if (value instanceof LocalDateTime) {
                    this.dateValue = (LocalDateTime) value;
                } else {
                    // 这里可以添加更复杂的日期解析逻辑
                    throw new IllegalArgumentException("日期类型值必须是LocalDateTime类型");
                }
                break;
            case JSON:
                if (value instanceof JsonNode) {
                    this.jsonValue = (JsonNode) value;
                } else {
                    // 这里可以添加JSON字符串解析逻辑
                    throw new IllegalArgumentException("JSON类型值必须是JsonNode类型");
                }
                break;
            default:
                throw new IllegalArgumentException("不支持的数据类型: " + type);
        }
        
        this.updatedBy = updatedBy;
        this.updatedAt = LocalDateTime.now();
        this.version++;
    }

    /**
     * 清空所有值字段
     */
    private void clearAllValues() {
        this.stringValue = null;
        this.numberValue = null;
        this.dateValue = null;
        this.booleanValue = null;
        this.jsonValue = null;
    }

    /**
     * 验证数据值是否符合指定的数据类型
     * 
     * @param value 要验证的值
     * @param dataType 数据类型
     * @return 验证结果消息，null表示验证通过
     */
    public static String validateValue(Object value, String dataType) {
        if (value == null) {
            return null; // null值总是有效的
        }

        DataType type = DataType.fromCode(dataType);
        switch (type) {
            case STRING:
                // 字符串类型接受任何值
                return null;
            case INTEGER:
                try {
                    if (value instanceof Number) {
                        return null;
                    }
                    Long.parseLong(value.toString());
                    return null;
                } catch (NumberFormatException e) {
                    return "值不是有效的整数";
                }
            case DECIMAL:
                try {
                    if (value instanceof Number) {
                        return null;
                    }
                    new BigDecimal(value.toString());
                    return null;
                } catch (NumberFormatException e) {
                    return "值不是有效的小数";
                }
            case BOOLEAN:
                if (value instanceof Boolean) {
                    return null;
                }
                String str = value.toString().toLowerCase();
                if ("true".equals(str) || "false".equals(str)) {
                    return null;
                }
                return "值不是有效的布尔值";
            case DATE:
            case DATETIME:
                if (value instanceof LocalDateTime) {
                    return null;
                }
                return "值不是有效的日期时间";
            case JSON:
                if (value instanceof JsonNode) {
                    return null;
                }
                return "值不是有效的JSON对象";
            default:
                return "不支持的数据类型: " + dataType;
        }
    }

    /**
     * 创建字符串类型的动态数据
     * 
     * @param dataId 数据ID
     * @param tableId 表ID
     * @param fieldId 字段ID
     * @param recordId 记录ID
     * @param value 字符串值
     * @param createdBy 创建人
     * @return 动态数据实例
     */
    public static DynamicData createStringData(String dataId, String tableId, String fieldId, 
                                             String recordId, String value, String createdBy) {
        DynamicData data = new DynamicData(dataId, tableId, fieldId, recordId, DataType.STRING.getCode());
        data.setStringValue(value);
        data.setCreatedBy(createdBy);
        data.setUpdatedBy(createdBy);
        return data;
    }

    /**
     * 创建整数类型的动态数据
     * 
     * @param dataId 数据ID
     * @param tableId 表ID
     * @param fieldId 字段ID
     * @param recordId 记录ID
     * @param value 整数值
     * @param createdBy 创建人
     * @return 动态数据实例
     */
    public static DynamicData createIntegerData(String dataId, String tableId, String fieldId, 
                                              String recordId, Long value, String createdBy) {
        DynamicData data = new DynamicData(dataId, tableId, fieldId, recordId, DataType.INTEGER.getCode());
        if (value != null) {
            data.setNumberValue(new BigDecimal(value));
        }
        data.setCreatedBy(createdBy);
        data.setUpdatedBy(createdBy);
        return data;
    }

    /**
     * 创建小数类型的动态数据
     * 
     * @param dataId 数据ID
     * @param tableId 表ID
     * @param fieldId 字段ID
     * @param recordId 记录ID
     * @param value 小数值
     * @param createdBy 创建人
     * @return 动态数据实例
     */
    public static DynamicData createDecimalData(String dataId, String tableId, String fieldId, 
                                              String recordId, BigDecimal value, String createdBy) {
        DynamicData data = new DynamicData(dataId, tableId, fieldId, recordId, DataType.DECIMAL.getCode());
        data.setNumberValue(value);
        data.setCreatedBy(createdBy);
        data.setUpdatedBy(createdBy);
        return data;
    }

    /**
     * 创建布尔类型的动态数据
     * 
     * @param dataId 数据ID
     * @param tableId 表ID
     * @param fieldId 字段ID
     * @param recordId 记录ID
     * @param value 布尔值
     * @param createdBy 创建人
     * @return 动态数据实例
     */
    public static DynamicData createBooleanData(String dataId, String tableId, String fieldId, 
                                              String recordId, Boolean value, String createdBy) {
        DynamicData data = new DynamicData(dataId, tableId, fieldId, recordId, DataType.BOOLEAN.getCode());
        data.setBooleanValue(value);
        data.setCreatedBy(createdBy);
        data.setUpdatedBy(createdBy);
        return data;
    }

    /**
     * 创建日期时间类型的动态数据
     * 
     * @param dataId 数据ID
     * @param tableId 表ID
     * @param fieldId 字段ID
     * @param recordId 记录ID
     * @param value 日期时间值
     * @param createdBy 创建人
     * @return 动态数据实例
     */
    public static DynamicData createDateTimeData(String dataId, String tableId, String fieldId, 
                                                String recordId, LocalDateTime value, String createdBy) {
        DynamicData data = new DynamicData(dataId, tableId, fieldId, recordId, DataType.DATETIME.getCode());
        data.setDateValue(value);
        data.setCreatedBy(createdBy);
        data.setUpdatedBy(createdBy);
        return data;
    }

    /**
     * 创建JSON类型的动态数据
     * 
     * @param dataId 数据ID
     * @param tableId 表ID
     * @param fieldId 字段ID
     * @param recordId 记录ID
     * @param value JSON值
     * @param createdBy 创建人
     * @return 动态数据实例
     */
    public static DynamicData createJsonData(String dataId, String tableId, String fieldId, 
                                           String recordId, JsonNode value, String createdBy) {
        DynamicData data = new DynamicData(dataId, tableId, fieldId, recordId, DataType.JSON.getCode());
        data.setJsonValue(value);
        data.setCreatedBy(createdBy);
        data.setUpdatedBy(createdBy);
        return data;
    }

    // Object方法重写

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DynamicData that = (DynamicData) o;
        return Objects.equals(dataId, that.dataId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataId);
    }

    @Override
    public String toString() {
        return "DynamicData{" +
                "dataId='" + dataId + '\'' +
                ", tableId='" + tableId + '\'' +
                ", fieldId='" + fieldId + '\'' +
                ", recordId='" + recordId + '\'' +
                ", dataType='" + dataType + '\'' +
                ", value=" + getValue() +
                ", version=" + version +
                ", createdBy='" + createdBy + '\'' +
                ", createdAt=" + createdAt +
                ", updatedBy='" + updatedBy + '\'' +
                ", updatedAt=" + updatedAt +
                '}';
    }
}