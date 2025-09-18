package com.aer.bloom.handler;


import com.aer.bloom.config.BloomFilterProperty;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RBloomFilter;
import org.redisson.api.RedissonClient;

@Slf4j
public class BloomFilterHandler {
    private RBloomFilter<String> bloomFilter;
    public BloomFilterHandler(RedissonClient redissonClient, BloomFilterProperty property){
        log.info("布隆过滤器初始化执行");
        RBloomFilter<String> rBloomFilter = redissonClient.getBloomFilter(property.getName());
        rBloomFilter.tryInit(property.getExpectedInsertions(), property.getFalseProbability());
        this.bloomFilter = rBloomFilter;
    }
    //添加元素
    public boolean add(String data) {
        return bloomFilter.add(data);
    }
    //判断是否存在
    //true=可能存在，false=一定不存在
    public boolean contains(String data) {
        return bloomFilter.contains(data);
    }
    //预估最大插入量
    public long getExpectedInsertions() {
        return bloomFilter.getExpectedInsertions();
    }
    //理论误判率
    public double getFalseProbability() {
        return bloomFilter.getFalseProbability();
    }

    //位数组大小
    public long getSize() {
        return bloomFilter.getSize();
    }

    //哈希函数个数
    public int getHashIterations() {
        return bloomFilter.getHashIterations();
    }

    //近似元素数量
    public long count() {
        return bloomFilter.count();
    }
}
