package com.dynamicmeta.mapper;

import com.dynamicmeta.entity.TableDefinition;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 表定义数据访问层接口
 * 
 * 提供表定义的CRUD操作，包括基础的增删改查功能、表名唯一性检查、
 * 按分类查询等业务相关的数据访问方法。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@Mapper
public interface TableDefinitionMapper {

    /**
     * 插入表定义
     * 
     * @param tableDefinition 表定义
     * @return 插入的记录数
     */
    int insert(TableDefinition tableDefinition);

    /**
     * 根据ID删除表定义
     * 
     * @param tableId 表ID
     * @return 删除的记录数
     */
    int deleteById(@Param("tableId") String tableId);

    /**
     * 更新表定义
     * 
     * @param tableDefinition 表定义
     * @return 更新的记录数
     */
    int updateById(TableDefinition tableDefinition);

    /**
     * 根据ID查询表定义
     * 
     * @param tableId 表ID
     * @return 表定义
     */
    TableDefinition selectById(@Param("tableId") String tableId);

    /**
     * 查询所有表定义
     * 
     * @return 表定义列表
     */
    List<TableDefinition> selectAll();

    /**
     * 根据表名查询表定义
     * 
     * @param tableName 表名
     * @return 表定义，如果不存在则返回null
     */
    TableDefinition selectByTableName(@Param("tableName") String tableName);

    /**
     * 检查表名是否已存在
     * 
     * @param tableName 表名
     * @return true如果表名已存在，否则false
     */
    boolean existsByTableName(@Param("tableName") String tableName);

    /**
     * 检查表名是否已存在（排除指定的表ID）
     * 
     * @param tableName 表名
     * @param excludeTableId 要排除的表ID
     * @return true如果表名已存在，否则false
     */
    boolean existsByTableNameExcluding(@Param("tableName") String tableName, 
                                      @Param("excludeTableId") String excludeTableId);

    /**
     * 根据分类查询表定义列表
     * 
     * @param category 分类名称
     * @return 表定义列表
     */
    List<TableDefinition> selectByCategory(@Param("category") String category);

    /**
     * 根据分类查询激活状态的表定义列表
     * 
     * @param category 分类名称
     * @return 激活状态的表定义列表
     */
    List<TableDefinition> selectActiveByCategoryOrderByName(@Param("category") String category);

    /**
     * 查询所有激活状态的表定义
     * 
     * @return 激活状态的表定义列表，按表名排序
     */
    List<TableDefinition> selectAllActiveOrderByName();

    /**
     * 查询所有分类列表
     * 
     * @return 分类名称列表（去重）
     */
    List<String> selectDistinctCategories();

    /**
     * 根据分类统计表的数量
     * 
     * @param category 分类名称
     * @return 表的数量
     */
    long countByCategory(@Param("category") String category);

    /**
     * 统计激活状态的表数量
     * 
     * @return 激活状态的表数量
     */
    long countActive();

    /**
     * 批量更新表的激活状态
     * 
     * @param tableIds 表ID列表
     * @param isActive 激活状态
     * @param updatedBy 更新人
     * @return 更新的记录数
     */
    int batchUpdateActiveStatus(@Param("tableIds") List<String> tableIds,
                               @Param("isActive") Boolean isActive,
                               @Param("updatedBy") String updatedBy);

    /**
     * 根据表ID列表查询表定义
     * 
     * @param tableIds 表ID列表
     * @return 表定义列表
     */
    List<TableDefinition> selectByTableIds(@Param("tableIds") List<String> tableIds);

    /**
     * 查询指定用户创建的表定义
     * 
     * @param createdBy 创建人
     * @return 表定义列表
     */
    List<TableDefinition> selectByCreatedBy(@Param("createdBy") String createdBy);

    /**
     * 软删除表定义（设置为非激活状态）
     * 
     * @param tableId 表ID
     * @param updatedBy 更新人
     * @return 更新的记录数
     */
    int softDeleteById(@Param("tableId") String tableId, @Param("updatedBy") String updatedBy);

    /**
     * 恢复软删除的表定义（设置为激活状态）
     * 
     * @param tableId 表ID
     * @param updatedBy 更新人
     * @return 更新的记录数
     */
    int restoreById(@Param("tableId") String tableId, @Param("updatedBy") String updatedBy);
}