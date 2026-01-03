package com.dynamicmeta.mapper;

import com.dynamicmeta.entity.AuditLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 审计日志数据访问层接口
 * 
 * 提供审计日志的插入和查询操作，包括按时间、用户、操作类型筛选、
 * 分页查询支持等业务相关的数据访问方法。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@Mapper
public interface AuditLogMapper {

    /**
     * 插入审计日志
     * 
     * @param auditLog 审计日志
     * @return 插入的记录数
     */
    int insert(AuditLog auditLog);

    /**
     * 根据ID删除审计日志
     * 
     * @param auditId 审计ID
     * @return 删除的记录数
     */
    int deleteById(@Param("auditId") String auditId);

    /**
     * 根据ID查询审计日志
     * 
     * @param auditId 审计ID
     * @return 审计日志
     */
    AuditLog selectById(@Param("auditId") String auditId);

    /**
     * 根据表ID查询审计日志
     * 
     * @param tableId 表ID
     * @return 审计日志列表，按时间倒序排列
     */
    List<AuditLog> selectByTableIdOrderByTimeDesc(@Param("tableId") String tableId);

    /**
     * 根据表ID和记录ID查询审计日志
     * 
     * @param tableId 表ID
     * @param recordId 记录ID
     * @return 审计日志列表，按时间倒序排列
     */
    List<AuditLog> selectByTableIdAndRecordIdOrderByTimeDesc(@Param("tableId") String tableId,
                                                             @Param("recordId") String recordId);

    /**
     * 根据操作类型查询审计日志
     * 
     * @param operationType 操作类型
     * @return 审计日志列表，按时间倒序排列
     */
    List<AuditLog> selectByOperationTypeOrderByTimeDesc(@Param("operationType") String operationType);

    /**
     * 根据操作用户查询审计日志
     * 
     * @param operatedBy 操作用户
     * @return 审计日志列表，按时间倒序排列
     */
    List<AuditLog> selectByOperatedByOrderByTimeDesc(@Param("operatedBy") String operatedBy);

    /**
     * 根据时间范围查询审计日志
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 审计日志列表，按时间倒序排列
     */
    List<AuditLog> selectByTimeRangeOrderByTimeDesc(@Param("startTime") LocalDateTime startTime,
                                                    @Param("endTime") LocalDateTime endTime);

    /**
     * 分页查询审计日志
     * 
     * @param offset 偏移量
     * @param limit 限制数量
     * @param tableId 表ID（可选）
     * @param recordId 记录ID（可选）
     * @param operationType 操作类型（可选）
     * @param operatedBy 操作用户（可选）
     * @param startTime 开始时间（可选）
     * @param endTime 结束时间（可选）
     * @return 审计日志列表
     */
    List<AuditLog> selectPageWithConditions(@Param("offset") int offset,
                                           @Param("limit") int limit,
                                           @Param("tableId") String tableId,
                                           @Param("recordId") String recordId,
                                           @Param("operationType") String operationType,
                                           @Param("operatedBy") String operatedBy,
                                           @Param("startTime") LocalDateTime startTime,
                                           @Param("endTime") LocalDateTime endTime);

    /**
     * 统计分页查询审计日志的总数
     * 
     * @param tableId 表ID（可选）
     * @param recordId 记录ID（可选）
     * @param operationType 操作类型（可选）
     * @param operatedBy 操作用户（可选）
     * @param startTime 开始时间（可选）
     * @param endTime 结束时间（可选）
     * @return 总记录数
     */
    long countPageWithConditions(@Param("tableId") String tableId,
                                @Param("recordId") String recordId,
                                @Param("operationType") String operationType,
                                @Param("operatedBy") String operatedBy,
                                @Param("startTime") LocalDateTime startTime,
                                @Param("endTime") LocalDateTime endTime);

    /**
     * 统计指定时间范围内的操作数量
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 操作数量
     */
    long countByTimeRange(@Param("startTime") LocalDateTime startTime,
                         @Param("endTime") LocalDateTime endTime);

    /**
     * 统计指定表的操作数量
     * 
     * @param tableId 表ID
     * @return 操作数量
     */
    long countByTableId(@Param("tableId") String tableId);

    /**
     * 统计指定用户的操作数量
     * 
     * @param operatedBy 操作用户
     * @return 操作数量
     */
    long countByOperatedBy(@Param("operatedBy") String operatedBy);

    /**
     * 统计各操作类型的数量分布
     * 
     * @param tableId 表ID（可选）
     * @param startTime 开始时间（可选）
     * @param endTime 结束时间（可选）
     * @return 操作类型统计列表
     */
    List<Map<String, Object>> selectOperationTypeStatistics(@Param("tableId") String tableId,
                                                            @Param("startTime") LocalDateTime startTime,
                                                            @Param("endTime") LocalDateTime endTime);

    /**
     * 统计各用户的操作数量分布
     * 
     * @param tableId 表ID（可选）
     * @param startTime 开始时间（可选）
     * @param endTime 结束时间（可选）
     * @return 用户操作统计列表
     */
    List<Map<String, Object>> selectUserOperationStatistics(@Param("tableId") String tableId,
                                                            @Param("startTime") LocalDateTime startTime,
                                                            @Param("endTime") LocalDateTime endTime);

    /**
     * 查询指定记录的变更历史
     * 
     * @param tableId 表ID
     * @param recordId 记录ID
     * @param limit 限制数量
     * @return 审计日志列表，按时间倒序排列
     */
    List<AuditLog> selectRecordHistory(@Param("tableId") String tableId,
                                      @Param("recordId") String recordId,
                                      @Param("limit") int limit);

    /**
     * 查询指定表的最近操作记录
     * 
     * @param tableId 表ID
     * @param limit 限制数量
     * @return 审计日志列表，按时间倒序排列
     */
    List<AuditLog> selectRecentOperations(@Param("tableId") String tableId,
                                         @Param("limit") int limit);

    /**
     * 查询系统的最近操作记录
     * 
     * @param limit 限制数量
     * @return 审计日志列表，按时间倒序排列
     */
    List<AuditLog> selectSystemRecentOperations(@Param("limit") int limit);

    /**
     * 根据表ID列表批量删除审计日志
     * 
     * @param tableIds 表ID列表
     * @return 删除的记录数
     */
    int deleteByTableIds(@Param("tableIds") List<String> tableIds);

    /**
     * 删除指定时间之前的审计日志
     * 
     * @param beforeTime 时间点
     * @return 删除的记录数
     */
    int deleteBeforeTime(@Param("beforeTime") LocalDateTime beforeTime);

    /**
     * 删除指定表的审计日志
     * 
     * @param tableId 表ID
     * @return 删除的记录数
     */
    int deleteByTableId(@Param("tableId") String tableId);

    /**
     * 查询指定时间范围内的每日操作统计
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 每日统计列表
     */
    List<Map<String, Object>> selectDailyOperationStatistics(@Param("startTime") LocalDateTime startTime,
                                                             @Param("endTime") LocalDateTime endTime);

    /**
     * 查询指定表的字段变更统计
     * 
     * @param tableId 表ID
     * @param startTime 开始时间（可选）
     * @param endTime 结束时间（可选）
     * @return 字段变更统计列表
     */
    List<Map<String, Object>> selectFieldChangeStatistics(@Param("tableId") String tableId,
                                                          @Param("startTime") LocalDateTime startTime,
                                                          @Param("endTime") LocalDateTime endTime);

    /**
     * 查询可疑操作记录（短时间内大量操作）
     * 
     * @param timeWindowMinutes 时间窗口（分钟）
     * @param operationThreshold 操作阈值
     * @return 可疑操作统计列表
     */
    List<Map<String, Object>> selectSuspiciousOperations(@Param("timeWindowMinutes") int timeWindowMinutes,
                                                         @Param("operationThreshold") int operationThreshold);

    /**
     * 批量插入审计日志
     * 
     * @param auditLogs 审计日志列表
     * @return 插入的记录数
     */
    int batchInsert(@Param("auditLogs") List<AuditLog> auditLogs);

    /**
     * 查询指定记录的特定操作类型历史
     * 
     * @param tableId 表ID
     * @param recordId 记录ID
     * @param operationType 操作类型
     * @return 审计日志列表，按时间倒序排列
     */
    List<AuditLog> selectRecordOperationHistory(@Param("tableId") String tableId,
                                               @Param("recordId") String recordId,
                                               @Param("operationType") String operationType);
}