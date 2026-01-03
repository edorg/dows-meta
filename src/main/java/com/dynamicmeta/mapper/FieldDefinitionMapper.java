package com.dynamicmeta.mapper;

import com.dynamicmeta.entity.FieldDefinition;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 字段定义数据访问层接口
 * 
 * 提供字段定义的CRUD操作，包括基础的增删改查功能、按表ID查询字段列表、
 * 字段排序功能等业务相关的数据访问方法。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@Mapper
public interface FieldDefinitionMapper {

    /**
     * 插入字段定义
     * 
     * @param fieldDefinition 字段定义
     * @return 插入的记录数
     */
    int insert(FieldDefinition fieldDefinition);

    /**
     * 根据ID删除字段定义
     * 
     * @param fieldId 字段ID
     * @return 删除的记录数
     */
    int deleteById(@Param("fieldId") String fieldId);

    /**
     * 更新字段定义
     * 
     * @param fieldDefinition 字段定义
     * @return 更新的记录数
     */
    int updateById(FieldDefinition fieldDefinition);

    /**
     * 根据ID查询字段定义
     * 
     * @param fieldId 字段ID
     * @return 字段定义
     */
    FieldDefinition selectById(@Param("fieldId") String fieldId);

    /**
     * 根据表ID查询字段定义列表
     * 
     * @param tableId 表ID
     * @return 字段定义列表，按排序顺序排列
     */
    List<FieldDefinition> selectByTableIdOrderBySortOrder(@Param("tableId") String tableId);

    /**
     * 根据表ID查询激活状态的字段定义列表
     * 
     * @param tableId 表ID
     * @return 激活状态的字段定义列表，按排序顺序排列
     */
    List<FieldDefinition> selectActiveByTableIdOrderBySortOrder(@Param("tableId") String tableId);

    /**
     * 根据表ID和字段名查询字段定义
     * 
     * @param tableId 表ID
     * @param fieldName 字段名
     * @return 字段定义，如果不存在则返回null
     */
    FieldDefinition selectByTableIdAndFieldName(@Param("tableId") String tableId, 
                                               @Param("fieldName") String fieldName);

    /**
     * 检查字段名在指定表中是否已存在
     * 
     * @param tableId 表ID
     * @param fieldName 字段名
     * @return true如果字段名已存在，否则false
     */
    boolean existsByTableIdAndFieldName(@Param("tableId") String tableId, 
                                       @Param("fieldName") String fieldName);

    /**
     * 检查字段名在指定表中是否已存在（排除指定的字段ID）
     * 
     * @param tableId 表ID
     * @param fieldName 字段名
     * @param excludeFieldId 要排除的字段ID
     * @return true如果字段名已存在，否则false
     */
    boolean existsByTableIdAndFieldNameExcluding(@Param("tableId") String tableId,
                                                @Param("fieldName") String fieldName,
                                                @Param("excludeFieldId") String excludeFieldId);

    /**
     * 根据表ID统计字段数量
     * 
     * @param tableId 表ID
     * @return 字段数量
     */
    long countByTableId(@Param("tableId") String tableId);

    /**
     * 根据表ID统计激活状态的字段数量
     * 
     * @param tableId 表ID
     * @return 激活状态的字段数量
     */
    long countActiveByTableId(@Param("tableId") String tableId);

    /**
     * 根据表ID统计必填字段数量
     * 
     * @param tableId 表ID
     * @return 必填字段数量
     */
    long countRequiredByTableId(@Param("tableId") String tableId);

    /**
     * 获取表中字段的最大排序顺序
     * 
     * @param tableId 表ID
     * @return 最大排序顺序，如果没有字段则返回0
     */
    Integer getMaxSortOrderByTableId(@Param("tableId") String tableId);

    /**
     * 批量更新字段的排序顺序
     * 
     * @param fieldIds 字段ID列表
     * @param sortOrders 对应的排序顺序列表
     * @param updatedBy 更新人
     * @return 更新的记录数
     */
    int batchUpdateSortOrder(@Param("fieldIds") List<String> fieldIds,
                            @Param("sortOrders") List<Integer> sortOrders,
                            @Param("updatedBy") String updatedBy);

    /**
     * 批量更新字段的激活状态
     * 
     * @param fieldIds 字段ID列表
     * @param isActive 激活状态
     * @param updatedBy 更新人
     * @return 更新的记录数
     */
    int batchUpdateActiveStatus(@Param("fieldIds") List<String> fieldIds,
                               @Param("isActive") Boolean isActive,
                               @Param("updatedBy") String updatedBy);

    /**
     * 根据字段ID列表查询字段定义
     * 
     * @param fieldIds 字段ID列表
     * @return 字段定义列表
     */
    List<FieldDefinition> selectByFieldIds(@Param("fieldIds") List<String> fieldIds);

    /**
     * 根据字段类型查询字段定义列表
     * 
     * @param fieldType 字段类型
     * @return 字段定义列表
     */
    List<FieldDefinition> selectByFieldType(@Param("fieldType") String fieldType);

    /**
     * 分页查询字段定义
     * 
     * @param offset 偏移量
     * @param limit 限制数量
     * @param tableId 表ID（可选）
     * @param fieldType 字段类型（可选）
     * @param isRequired 是否必填（可选）
     * @param isActive 激活状态（可选）
     * @param keyword 关键词搜索（字段名或显示名称，可选）
     * @return 字段定义列表
     */
    List<FieldDefinition> selectPageWithConditions(@Param("offset") int offset,
                                                  @Param("limit") int limit,
                                                  @Param("tableId") String tableId,
                                                  @Param("fieldType") String fieldType,
                                                  @Param("isRequired") Boolean isRequired,
                                                  @Param("isActive") Boolean isActive,
                                                  @Param("keyword") String keyword);

    /**
     * 统计分页查询字段定义的总数
     * 
     * @param tableId 表ID（可选）
     * @param fieldType 字段类型（可选）
     * @param isRequired 是否必填（可选）
     * @param isActive 激活状态（可选）
     * @param keyword 关键词搜索（字段名或显示名称，可选）
     * @return 总记录数
     */
    long countPageWithConditions(@Param("tableId") String tableId,
                                @Param("fieldType") String fieldType,
                                @Param("isRequired") Boolean isRequired,
                                @Param("isActive") Boolean isActive,
                                @Param("keyword") String keyword);

    /**
     * 根据表ID删除所有字段定义
     * 
     * @param tableId 表ID
     * @return 删除的记录数
     */
    int deleteByTableId(@Param("tableId") String tableId);

    /**
     * 软删除字段定义（设置为非激活状态）
     * 
     * @param fieldId 字段ID
     * @param updatedBy 更新人
     * @return 更新的记录数
     */
    int softDeleteById(@Param("fieldId") String fieldId, @Param("updatedBy") String updatedBy);

    /**
     * 恢复软删除的字段定义（设置为激活状态）
     * 
     * @param fieldId 字段ID
     * @param updatedBy 更新人
     * @return 更新的记录数
     */
    int restoreById(@Param("fieldId") String fieldId, @Param("updatedBy") String updatedBy);

    /**
     * 查询指定用户创建的字段定义
     * 
     * @param createdBy 创建人
     * @return 字段定义列表
     */
    List<FieldDefinition> selectByCreatedBy(@Param("createdBy") String createdBy);

    /**
     * 根据表ID列表批量删除字段定义
     * 
     * @param tableIds 表ID列表
     * @return 删除的记录数
     */
    int deleteByTableIds(@Param("tableIds") List<String> tableIds);
}