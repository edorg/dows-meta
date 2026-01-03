package com.dynamicmeta.mapper;

import com.dynamicmeta.entity.TableDefinition;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mybatisflex.core.paginate.Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * TableDefinitionMapper测试类
 * 
 * 测试表定义数据访问层的所有功能，包括CRUD操作、查询方法、
 * 分页查询、批量操作等。
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
class TableDefinitionMapperTest {

    @Autowired
    private TableDefinitionMapper tableDefinitionMapper;

    @Autowired
    private ObjectMapper objectMapper;

    private TableDefinition testTable1;
    private TableDefinition testTable2;
    private TableDefinition testTable3;

    @BeforeEach
    void setUp() throws Exception {
        // 创建测试数据
        testTable1 = new TableDefinition("table1", "user_info", "用户信息");
        testTable1.setDescription("用户基本信息表");
        testTable1.setCategory("user");
        testTable1.setCreatedBy("admin");
        testTable1.setUpdatedBy("admin");
        
        // 设置扩展属性
        JsonNode extendedProps = objectMapper.readTree("{\"icon\":\"user\",\"color\":\"blue\"}");
        testTable1.setExtendedProperties(extendedProps);

        testTable2 = new TableDefinition("table2", "product_info", "产品信息");
        testTable2.setDescription("产品基本信息表");
        testTable2.setCategory("product");
        testTable2.setCreatedBy("admin");
        testTable2.setUpdatedBy("admin");

        testTable3 = new TableDefinition("table3", "order_info", "订单信息");
        testTable3.setDescription("订单基本信息表");
        testTable3.setCategory("order");
        testTable3.setIsActive(false); // 设置为非激活状态
        testTable3.setCreatedBy("user1");
        testTable3.setUpdatedBy("user1");

        // 插入测试数据
        tableDefinitionMapper.insert(testTable1);
        tableDefinitionMapper.insert(testTable2);
        tableDefinitionMapper.insert(testTable3);
    }

    @Test
    void testBasicCRUDOperations() {
        // 测试插入
        TableDefinition newTable = new TableDefinition("table4", "test_table", "测试表");
        newTable.setCreatedBy("test");
        newTable.setUpdatedBy("test");
        
        int insertResult = tableDefinitionMapper.insert(newTable);
        assertThat(insertResult).isEqualTo(1);

        // 测试根据ID查询
        TableDefinition found = tableDefinitionMapper.selectOneById("table4");
        assertThat(found).isNotNull();
        assertThat(found.getTableName()).isEqualTo("test_table");
        assertThat(found.getDisplayName()).isEqualTo("测试表");

        // 测试更新
        found.setDisplayName("更新后的测试表");
        found.setDescription("更新后的描述");
        found.setUpdatedBy("updater");
        found.setUpdatedAt(LocalDateTime.now());
        
        int updateResult = tableDefinitionMapper.update(found);
        assertThat(updateResult).isEqualTo(1);

        // 验证更新结果
        TableDefinition updated = tableDefinitionMapper.selectOneById("table4");
        assertThat(updated.getDisplayName()).isEqualTo("更新后的测试表");
        assertThat(updated.getDescription()).isEqualTo("更新后的描述");
        assertThat(updated.getUpdatedBy()).isEqualTo("updater");

        // 测试删除
        int deleteResult = tableDefinitionMapper.deleteById("table4");
        assertThat(deleteResult).isEqualTo(1);

        // 验证删除结果
        TableDefinition deleted = tableDefinitionMapper.selectOneById("table4");
        assertThat(deleted).isNull();
    }

    @Test
    void testSelectByTableName() {
        TableDefinition found = tableDefinitionMapper.selectByTableName("user_info");
        assertThat(found).isNotNull();
        assertThat(found.getTableId()).isEqualTo("table1");
        assertThat(found.getDisplayName()).isEqualTo("用户信息");

        TableDefinition notFound = tableDefinitionMapper.selectByTableName("non_existent");
        assertThat(notFound).isNull();
    }

    @Test
    void testExistsByTableName() {
        boolean exists = tableDefinitionMapper.existsByTableName("user_info");
        assertThat(exists).isTrue();

        boolean notExists = tableDefinitionMapper.existsByTableName("non_existent");
        assertThat(notExists).isFalse();
    }

    @Test
    void testExistsByTableNameExcluding() {
        // 测试排除自身的情况
        boolean exists = tableDefinitionMapper.existsByTableNameExcluding("user_info", "table1");
        assertThat(exists).isFalse();

        // 测试不排除自身的情况
        boolean existsOther = tableDefinitionMapper.existsByTableNameExcluding("user_info", "table2");
        assertThat(existsOther).isTrue();

        // 测试不存在的表名
        boolean notExists = tableDefinitionMapper.existsByTableNameExcluding("non_existent", "table1");
        assertThat(notExists).isFalse();
    }

    @Test
    void testSelectByCategory() {
        List<TableDefinition> userTables = tableDefinitionMapper.selectByCategory("user");
        assertThat(userTables).hasSize(1);
        assertThat(userTables.get(0).getTableName()).isEqualTo("user_info");

        List<TableDefinition> productTables = tableDefinitionMapper.selectByCategory("product");
        assertThat(productTables).hasSize(1);
        assertThat(productTables.get(0).getTableName()).isEqualTo("product_info");

        List<TableDefinition> nonExistentTables = tableDefinitionMapper.selectByCategory("non_existent");
        assertThat(nonExistentTables).isEmpty();
    }

    @Test
    void testSelectActiveByCategoryOrderByName() {
        List<TableDefinition> activeTables = tableDefinitionMapper.selectActiveByCategoryOrderByName("user");
        assertThat(activeTables).hasSize(1);
        assertThat(activeTables.get(0).getTableName()).isEqualTo("user_info");

        // order_info表是非激活状态，不应该被查询到
        List<TableDefinition> orderTables = tableDefinitionMapper.selectActiveByCategoryOrderByName("order");
        assertThat(orderTables).isEmpty();
    }

    @Test
    void testSelectAllActiveOrderByName() {
        List<TableDefinition> activeTables = tableDefinitionMapper.selectAllActiveOrderByName();
        assertThat(activeTables).hasSize(2); // table1 和 table2 是激活状态
        
        // 验证排序（按表名排序）
        assertThat(activeTables.get(0).getTableName()).isEqualTo("product_info");
        assertThat(activeTables.get(1).getTableName()).isEqualTo("user_info");
    }

    @Test
    void testSelectDistinctCategories() {
        List<String> categories = tableDefinitionMapper.selectDistinctCategories();
        assertThat(categories).hasSize(3);
        assertThat(categories).containsExactlyInAnyOrder("user", "product", "order");
    }

    @Test
    void testCountByCategory() {
        long userCount = tableDefinitionMapper.countByCategory("user");
        assertThat(userCount).isEqualTo(1);

        long productCount = tableDefinitionMapper.countByCategory("product");
        assertThat(productCount).isEqualTo(1);

        long nonExistentCount = tableDefinitionMapper.countByCategory("non_existent");
        assertThat(nonExistentCount).isEqualTo(0);
    }

    @Test
    void testCountActive() {
        long activeCount = tableDefinitionMapper.countActive();
        assertThat(activeCount).isEqualTo(2); // table1 和 table2 是激活状态
    }

    @Test
    void testSelectPageWithConditions() {
        // 测试无条件分页查询
        Page<TableDefinition> page1 = new Page<>(1, 2);
        Page<TableDefinition> result1 = tableDefinitionMapper.selectPageWithConditions(page1, null, null, null);
        assertThat(result1.getRecords()).hasSize(2);
        assertThat(result1.getTotalRow()).isEqualTo(3);

        // 测试按分类过滤
        Page<TableDefinition> page2 = new Page<>(1, 10);
        Page<TableDefinition> result2 = tableDefinitionMapper.selectPageWithConditions(page2, "user", null, null);
        assertThat(result2.getRecords()).hasSize(1);
        assertThat(result2.getRecords().get(0).getTableName()).isEqualTo("user_info");

        // 测试按激活状态过滤
        Page<TableDefinition> page3 = new Page<>(1, 10);
        Page<TableDefinition> result3 = tableDefinitionMapper.selectPageWithConditions(page3, null, true, null);
        assertThat(result3.getRecords()).hasSize(2);

        // 测试关键词搜索
        Page<TableDefinition> page4 = new Page<>(1, 10);
        Page<TableDefinition> result4 = tableDefinitionMapper.selectPageWithConditions(page4, null, null, "用户");
        assertThat(result4.getRecords()).hasSize(1);
        assertThat(result4.getRecords().get(0).getDisplayName()).contains("用户");

        // 测试组合条件
        Page<TableDefinition> page5 = new Page<>(1, 10);
        Page<TableDefinition> result5 = tableDefinitionMapper.selectPageWithConditions(page5, "user", true, "用户");
        assertThat(result5.getRecords()).hasSize(1);
    }

    @Test
    void testBatchUpdateActiveStatus() {
        List<String> tableIds = Arrays.asList("table1", "table2");
        
        // 批量设置为非激活状态
        int updateCount = tableDefinitionMapper.batchUpdateActiveStatus(tableIds, false, "batch_updater");
        assertThat(updateCount).isEqualTo(2);

        // 验证更新结果
        TableDefinition table1 = tableDefinitionMapper.selectOneById("table1");
        TableDefinition table2 = tableDefinitionMapper.selectOneById("table2");
        assertThat(table1.getIsActive()).isFalse();
        assertThat(table2.getIsActive()).isFalse();
        assertThat(table1.getUpdatedBy()).isEqualTo("batch_updater");
        assertThat(table2.getUpdatedBy()).isEqualTo("batch_updater");

        // 批量恢复为激活状态
        int restoreCount = tableDefinitionMapper.batchUpdateActiveStatus(tableIds, true, "batch_restorer");
        assertThat(restoreCount).isEqualTo(2);

        // 验证恢复结果
        table1 = tableDefinitionMapper.selectOneById("table1");
        table2 = tableDefinitionMapper.selectOneById("table2");
        assertThat(table1.getIsActive()).isTrue();
        assertThat(table2.getIsActive()).isTrue();
        assertThat(table1.getUpdatedBy()).isEqualTo("batch_restorer");
        assertThat(table2.getUpdatedBy()).isEqualTo("batch_restorer");
    }

    @Test
    void testSelectByTableIds() {
        List<String> tableIds = Arrays.asList("table1", "table3");
        List<TableDefinition> tables = tableDefinitionMapper.selectByTableIds(tableIds);
        
        assertThat(tables).hasSize(2);
        assertThat(tables).extracting(TableDefinition::getTableId)
                         .containsExactlyInAnyOrder("table1", "table3");
    }

    @Test
    void testSelectByCreatedBy() {
        List<TableDefinition> adminTables = tableDefinitionMapper.selectByCreatedBy("admin");
        assertThat(adminTables).hasSize(2);
        assertThat(adminTables).extracting(TableDefinition::getTableId)
                               .containsExactlyInAnyOrder("table1", "table2");

        List<TableDefinition> user1Tables = tableDefinitionMapper.selectByCreatedBy("user1");
        assertThat(user1Tables).hasSize(1);
        assertThat(user1Tables.get(0).getTableId()).isEqualTo("table3");

        List<TableDefinition> nonExistentTables = tableDefinitionMapper.selectByCreatedBy("non_existent");
        assertThat(nonExistentTables).isEmpty();
    }

    @Test
    void testSoftDeleteById() {
        // 验证初始状态
        TableDefinition table = tableDefinitionMapper.selectOneById("table1");
        assertThat(table.getIsActive()).isTrue();

        // 执行软删除
        int deleteCount = tableDefinitionMapper.softDeleteById("table1", "deleter");
        assertThat(deleteCount).isEqualTo(1);

        // 验证软删除结果
        table = tableDefinitionMapper.selectOneById("table1");
        assertThat(table.getIsActive()).isFalse();
        assertThat(table.getUpdatedBy()).isEqualTo("deleter");
    }

    @Test
    void testRestoreById() {
        // 先软删除
        tableDefinitionMapper.softDeleteById("table1", "deleter");
        
        // 验证删除状态
        TableDefinition table = tableDefinitionMapper.selectOneById("table1");
        assertThat(table.getIsActive()).isFalse();

        // 执行恢复
        int restoreCount = tableDefinitionMapper.restoreById("table1", "restorer");
        assertThat(restoreCount).isEqualTo(1);

        // 验证恢复结果
        table = tableDefinitionMapper.selectOneById("table1");
        assertThat(table.getIsActive()).isTrue();
        assertThat(table.getUpdatedBy()).isEqualTo("restorer");
    }

    @Test
    void testExtendedPropertiesHandling() {
        // 验证扩展属性的正确存储和读取
        TableDefinition table = tableDefinitionMapper.selectOneById("table1");
        assertThat(table.getExtendedProperties()).isNotNull();
        
        JsonNode extendedProps = table.getExtendedProperties();
        assertThat(extendedProps.get("icon").asText()).isEqualTo("user");
        assertThat(extendedProps.get("color").asText()).isEqualTo("blue");
    }

    @Test
    void testEmptyResultHandling() {
        // 测试查询不存在的记录
        TableDefinition notFound = tableDefinitionMapper.selectOneById("non_existent");
        assertThat(notFound).isNull();

        // 测试空列表查询
        List<TableDefinition> emptyList = tableDefinitionMapper.selectByCategory("non_existent_category");
        assertThat(emptyList).isEmpty();

        // 测试空ID列表查询
        List<TableDefinition> emptyIdList = tableDefinitionMapper.selectByTableIds(Arrays.asList());
        assertThat(emptyIdList).isEmpty();
    }

    @Test
    void testNullParameterHandling() {
        // 测试null参数的处理
        boolean exists = tableDefinitionMapper.existsByTableName(null);
        assertThat(exists).isFalse();

        List<TableDefinition> nullCategoryList = tableDefinitionMapper.selectByCategory(null);
        assertThat(nullCategoryList).isEmpty();
    }
}