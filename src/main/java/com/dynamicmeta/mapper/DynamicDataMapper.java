package com.dynamicmeta.mapper;

import com.dynamicmeta.entity.DynamicData;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 动态数据数据访问层接口
 * 
 * 提供动态数据的CRUD操作，包括基础的增删改查功能、按表和记录ID的查询、
 * 批量操作支持等业务相关的数据访问方法。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@Mapper
public interface DynamicDataMapper {

    /**
     * 插入动态数据
     * 
     * @param dynamicData 动态数据
     * @return 插入的记录数
     */
    int insert(DynamicData dynamicData);

    /**
     * 根据ID删除动态数据
     * 
     * @param dataId 数据ID
     * @return 删除的记录数
     */
    int deleteById(@Param("dataId") String dataId);

    /**
     * 更新动态数据
     * 
     * @param dynamicData 动态数据
     * @return 更新的记录数
     */
    int updateById(DynamicData dynamicData);

    /**
     * 根据ID查询动态数据
     * 
     * @param dataId 数据ID
     * @return 动态数据
     */
    DynamicData selectById(@Param("dataId") String dataId);

    /**
     * 根据表ID和记录ID查询动态数据列表
     * 
     * @param tableId 表ID
     * @param recordId 记录ID
     * @return 动态数据列表
     */
    List<DynamicData> selectByTableIdAndRecordId(@Param("tableId") String tableId, 
                                                 @Param("recordId") String recordId);

    /**
     * 根据表ID查询所有动态数据
     * 
     * @param tableId 表ID
     * @return 动态数据列表
     */
    List<DynamicData> selectByTableId(@Param("tableId") String tableId);

    /**
     * 根据表ID和字段名查询动态数据列表
     * 
     * @param tableId 表ID
     * @param fieldName 字段名
     * @return 动态数据列表
     */
    List<DynamicData> selectByTableIdAndFieldName(@Param("tableId") String tableId, 
                                                  @Param("fieldName") String fieldName);

    /**
     * 根据表ID、记录ID和字段名查询单个动态数据
     * 
     * @param tableId 表ID
     * @param recordId 记录ID
     * @param fieldName 字段名
     * @return 动态数据，如果不存在则返回null
     */
    DynamicData selectByTableIdAndRecordIdAndFieldName(@Param("tableId") String tableId,
                                                       @Param("recordId") String recordId,
                                                       @Param("fieldName") String fieldName);

    /**
     * 根据表ID统计记录数量
     * 
     * @param tableId 表ID
     * @return 记录数量（去重后的recordId数量）
     */
    long countRecordsByTableId(@Param("tableId") String tableId);

    /**
     * 根据表ID查询所有不重复的记录ID
     * 
     * @param tableId 表ID
     * @return 记录ID列表
     */
    List<String> selectDistinctRecordIdsByTableId(@Param("tableId") String tableId);

    /**
     * 根据表ID和记录ID列表查询动态数据
     * 
     * @param tableId 表ID
     * @param recordIds 记录ID列表
     * @return 动态数据列表
     */
    List<DynamicData> selectByTableIdAndRecordIds(@Param("tableId") String tableId,
                                                  @Param("recordIds") List<String> recordIds);

    /**
     * 批量插入动态数据
     * 
     * @param dataList 动态数据列表
     * @return 插入的记录数
     */
    int batchInsert(@Param("dataList") List<DynamicData> dataList);

    /**
     * 批量更新动态数据
     * 
     * @param dataList 动态数据列表
     * @return 更新的记录数
     */
    int batchUpdate(@Param("dataList") List<DynamicData> dataList);

    /**
     * 根据表ID和记录ID删除动态数据
     * 
     * @param tableId 表ID
     * @param recordId 记录ID
     * @return 删除的记录数
     */
    int deleteByTableIdAndRecordId(@Param("tableId") String tableId, 
                                  @Param("recordId") String recordId);

    /**
     * 根据表ID和记录ID列表批量删除动态数据
     * 
     * @param tableId 表ID
     * @param recordIds 记录ID列表
     * @return 删除的记录数
     */
    int deleteByTableIdAndRecordIds(@Param("tableId") String tableId,
                                   @Param("recordIds") List<String> recordIds);

    /**
     * 根据表ID删除所有动态数据
     * 
     * @param tableId 表ID
     * @return 删除的记录数
     */
    int deleteByTableId(@Param("tableId") String tableId);

    /**
     * 根据表ID列表批量删除动态数据
     * 
     * @param tableIds 表ID列表
     * @return 删除的记录数
     */
    int deleteByTableIds(@Param("tableIds") List<String> tableIds);

    /**
     * 根据表ID、记录ID和字段名删除动态数据
     * 
     * @param tableId 表ID
     * @param recordId 记录ID
     * @param fieldName 字段名
     * @return 删除的记录数
     */
    int deleteByTableIdAndRecordIdAndFieldName(@Param("tableId") String tableId,
                                              @Param("recordId") String recordId,
                                              @Param("fieldName") String fieldName);

    /**
     * 分页查询记录（按记录ID分组）
     * 
     * @param offset 偏移量
     * @param limit 限制数量
     * @param tableId 表ID
     * @param fieldConditions 字段条件（字段名 -> 值的映射）
     * @return 记录ID列表
     */
    List<String> selectRecordIdsPageWithConditions(@Param("offset") int offset,
                                                  @Param("limit") int limit,
                                                  @Param("tableId") String tableId,
                                                  @Param("fieldConditions") Map<String, Object> fieldConditions);

    /**
     * 统计分页查询记录的总数
     * 
     * @param tableId 表ID
     * @param fieldConditions 字段条件（字段名 -> 值的映射）
     * @return 总记录数
     */
    long countRecordIdsPageWithConditions(@Param("tableId") String tableId,
                                         @Param("fieldConditions") Map<String, Object> fieldConditions);

    /**
     * 根据字段值条件查询记录ID列表
     * 
     * @param tableId 表ID
     * @param fieldConditions 字段条件（字段名 -> 值的映射）
     * @return 记录ID列表
     */
    List<String> selectRecordIdsByFieldConditions(@Param("tableId") String tableId,
                                                 @Param("fieldConditions") Map<String, Object> fieldConditions);

    /**
     * 根据字段值模糊查询记录ID列表
     * 
     * @param tableId 表ID
     * @param fieldName 字段名
     * @param keyword 关键词
     * @return 记录ID列表
     */
    List<String> selectRecordIdsByFieldLike(@Param("tableId") String tableId,
                                           @Param("fieldName") String fieldName,
                                           @Param("keyword") String keyword);

    /**
     * 根据字段值范围查询记录ID列表
     * 
     * @param tableId 表ID
     * @param fieldName 字段名
     * @param minValue 最小值
     * @param maxValue 最大值
     * @return 记录ID列表
     */
    List<String> selectRecordIdsByFieldRange(@Param("tableId") String tableId,
                                            @Param("fieldName") String fieldName,
                                            @Param("minValue") Object minValue,
                                            @Param("maxValue") Object maxValue);

    /**
     * 统计字段值的分布情况
     * 
     * @param tableId 表ID
     * @param fieldName 字段名
     * @return 值分布统计（值 -> 数量的映射）
     */
    List<Map<String, Object>> selectFieldValueDistribution(@Param("tableId") String tableId,
                                                           @Param("fieldName") String fieldName);

    /**
     * 查询指定用户创建的动态数据
     * 
     * @param createdBy 创建人
     * @return 动态数据列表
     */
    List<DynamicData> selectByCreatedBy(@Param("createdBy") String createdBy);

    /**
     * 根据创建时间范围查询动态数据
     * 
     * @param tableId 表ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 动态数据列表
     */
    List<DynamicData> selectByTableIdAndTimeRange(@Param("tableId") String tableId,
                                                  @Param("startTime") java.time.LocalDateTime startTime,
                                                  @Param("endTime") java.time.LocalDateTime endTime);

    /**
     * 检查记录是否存在
     * 
     * @param tableId 表ID
     * @param recordId 记录ID
     * @return true如果记录存在，否则false
     */
    boolean existsByTableIdAndRecordId(@Param("tableId") String tableId, 
                                      @Param("recordId") String recordId);

    /**
     * 获取表中的最新记录ID（按创建时间排序）
     * 
     * @param tableId 表ID
     * @param limit 限制数量
     * @return 记录ID列表
     */
    List<String> selectLatestRecordIds(@Param("tableId") String tableId, 
                                      @Param("limit") int limit);
}