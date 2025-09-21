package com.aer.user.algorithm;

import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;
import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;

import java.util.Collection;
import java.util.Properties;

/**
 * 字符串哈希取模分片算法
 * 用于替代ShardingSphere 5.5.2中被限制使用的HASH_MOD算法
 */
public class StringHashModShardingAlgorithm implements StandardShardingAlgorithm<String> {
    
    private Properties props = new Properties();
    private int shardingCount = 2;
    
    @Override
    public void init(Properties props) {
        this.props = props;
        if (props != null && props.containsKey("sharding-count")) {
            shardingCount = Integer.parseInt(props.getProperty("sharding-count"));
        }
    }
    
    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<String> shardingValue) {
        String value = shardingValue.getValue();
        // 对字符串进行哈希处理，然后取模
        int hashCode = value.hashCode();
        hashCode = hashCode^(hashCode>>16);
        int index = Math.abs(hashCode) & (shardingCount-1);
        
        // 查找匹配的目标表或数据库
        for (String targetName : availableTargetNames) {
            if (targetName.endsWith("_" + index)) {
                return targetName;
            }
        }
        
        throw new IllegalArgumentException("Unable to find a shard for value: " + value);
    }
    
    @Override
    public Collection<String> doSharding(Collection<String> availableTargetNames, RangeShardingValue<String> shardingValue) {
        // 对于范围查询，返回所有可能的分片
        return availableTargetNames;
    }
    
    @Override
    public String getType() {
        return "STRING_HASH_MOD";
    }
}