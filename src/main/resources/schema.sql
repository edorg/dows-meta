-- 动态元数据服务数据库表结构
-- 创建时间: 2025-01-03

-- 系统表定义表
CREATE TABLE IF NOT EXISTS sys_table_definition (
    table_id VARCHAR(64) PRIMARY KEY,
    table_name VARCHAR(100) NOT NULL UNIQUE,
    display_name VARCHAR(200),
    description TEXT,
    category VARCHAR(50),
    is_active BOOLEAN DEFAULT TRUE,
    created_by VARCHAR(64),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(64),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version VARCHAR(20) DEFAULT '1.0',
    extended_properties JSON
);

-- 创建索引
CREATE INDEX IF NOT EXISTS idx_table_name ON sys_table_definition(table_name);
CREATE INDEX IF NOT EXISTS idx_category ON sys_table_definition(category);
CREATE INDEX IF NOT EXISTS idx_is_active ON sys_table_definition(is_active);

-- 系统字段定义表
CREATE TABLE IF NOT EXISTS sys_field_definition (
    field_id VARCHAR(64) PRIMARY KEY,
    table_id VARCHAR(64) NOT NULL,
    field_name VARCHAR(100) NOT NULL,
    display_name VARCHAR(200),
    field_type VARCHAR(20) NOT NULL CHECK (field_type IN ('STRING', 'INTEGER', 'DECIMAL', 'BOOLEAN', 'DATE', 'DATETIME', 'JSON')),
    max_length INT,
    precision_val INT,
    scale_val INT,
    is_required BOOLEAN DEFAULT FALSE,
    is_unique BOOLEAN DEFAULT FALSE,
    default_value TEXT,
    validation_rules JSON,
    sort_order INT DEFAULT 0,
    is_active BOOLEAN DEFAULT TRUE,
    created_by VARCHAR(64),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(64),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (table_id) REFERENCES sys_table_definition(table_id) ON DELETE CASCADE,
    UNIQUE (table_id, field_name)
);

-- 创建索引
CREATE INDEX IF NOT EXISTS idx_field_table_id ON sys_field_definition(table_id);
CREATE INDEX IF NOT EXISTS idx_field_type ON sys_field_definition(field_type);
CREATE INDEX IF NOT EXISTS idx_sort_order ON sys_field_definition(sort_order);

-- 系统动态数据表
CREATE TABLE IF NOT EXISTS sys_dynamic_data (
    data_id VARCHAR(64) PRIMARY KEY,
    table_id VARCHAR(64) NOT NULL,
    field_id VARCHAR(64) NOT NULL,
    record_id VARCHAR(64) NOT NULL,
    string_value TEXT,
    number_value DECIMAL(20,6),
    date_value TIMESTAMP,
    boolean_value BOOLEAN,
    json_value JSON,
    data_type VARCHAR(20) NOT NULL,
    version INT DEFAULT 1,
    created_by VARCHAR(64),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(64),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (table_id) REFERENCES sys_table_definition(table_id) ON DELETE CASCADE,
    FOREIGN KEY (field_id) REFERENCES sys_field_definition(field_id) ON DELETE CASCADE,
    UNIQUE (record_id, field_id)
);

-- 创建索引
CREATE INDEX IF NOT EXISTS idx_data_table_record ON sys_dynamic_data(table_id, record_id);
CREATE INDEX IF NOT EXISTS idx_data_field_id ON sys_dynamic_data(field_id);
CREATE INDEX IF NOT EXISTS idx_data_type ON sys_dynamic_data(data_type);

-- 系统审计日志表
CREATE TABLE IF NOT EXISTS sys_audit_log (
    audit_id VARCHAR(64) PRIMARY KEY,
    table_id VARCHAR(64),
    record_id VARCHAR(64),
    operation_type VARCHAR(10) NOT NULL CHECK (operation_type IN ('INSERT', 'UPDATE', 'DELETE')),
    old_values JSON,
    new_values JSON,
    changed_fields JSON,
    operation_user VARCHAR(64),
    operation_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    client_ip VARCHAR(45),
    user_agent TEXT
);

-- 创建索引
CREATE INDEX IF NOT EXISTS idx_audit_table_record ON sys_audit_log(table_id, record_id);
CREATE INDEX IF NOT EXISTS idx_audit_operation_type ON sys_audit_log(operation_type);
CREATE INDEX IF NOT EXISTS idx_audit_operation_time ON sys_audit_log(operation_time);
CREATE INDEX IF NOT EXISTS idx_audit_operation_user ON sys_audit_log(operation_user);