package com.aer.lock.config;

import com.aer.lock.aspect.LockAspect;
import com.aer.lock.factory.LockFactory;
import org.redisson.api.RedissonClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LockConfig {
    @Bean
    public LockFactory lockFactory(RedissonClient redissonClient){
        return new LockFactory(redissonClient);
    }
    @Bean
    public LockAspect lockAspect(LockFactory lockFactory){
        return new LockAspect(lockFactory);
    }
}
