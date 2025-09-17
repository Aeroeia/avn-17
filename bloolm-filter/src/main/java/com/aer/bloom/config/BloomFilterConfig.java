package com.aer.bloom.config;

import com.aer.bloom.handler.BloomFilterHandler;
import org.redisson.api.RedissonClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BloomFilterConfig {
    @Bean
    public BloomFilterHandler bloomFilterHandler(RedissonClient redissonClient){
        return new BloomFilterHandler(redissonClient,new BloomFilterProperty());
    }
}
