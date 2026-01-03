package com.dynamicmeta.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 动态元数据服务配置属性
 * 
 * @author Dynamic Metadata Service
 * @version 1.0.0
 */
@Component
@ConfigurationProperties(prefix = "dynamic-metadata")
public class DynamicMetadataProperties {

    private Cache cache = new Cache();
    private Audit audit = new Audit();
    private Batch batch = new Batch();

    public Cache getCache() {
        return cache;
    }

    public void setCache(Cache cache) {
        this.cache = cache;
    }

    public Audit getAudit() {
        return audit;
    }

    public void setAudit(Audit audit) {
        this.audit = audit;
    }

    public Batch getBatch() {
        return batch;
    }

    public void setBatch(Batch batch) {
        this.batch = batch;
    }

    /**
     * 缓存配置
     */
    public static class Cache {
        private int schemaCacheSize = 1000;
        private int schemaCacheTtl = 3600;

        public int getSchemaCacheSize() {
            return schemaCacheSize;
        }

        public void setSchemaCacheSize(int schemaCacheSize) {
            this.schemaCacheSize = schemaCacheSize;
        }

        public int getSchemaCacheTtl() {
            return schemaCacheTtl;
        }

        public void setSchemaCacheTtl(int schemaCacheTtl) {
            this.schemaCacheTtl = schemaCacheTtl;
        }
    }

    /**
     * 审计配置
     */
    public static class Audit {
        private boolean enabled = true;
        private int retentionDays = 90;

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public int getRetentionDays() {
            return retentionDays;
        }

        public void setRetentionDays(int retentionDays) {
            this.retentionDays = retentionDays;
        }
    }

    /**
     * 批量操作配置
     */
    public static class Batch {
        private int maxBatchSize = 1000;
        private int timeoutSeconds = 300;

        public int getMaxBatchSize() {
            return maxBatchSize;
        }

        public void setMaxBatchSize(int maxBatchSize) {
            this.maxBatchSize = maxBatchSize;
        }

        public int getTimeoutSeconds() {
            return timeoutSeconds;
        }

        public void setTimeoutSeconds(int timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
        }
    }
}