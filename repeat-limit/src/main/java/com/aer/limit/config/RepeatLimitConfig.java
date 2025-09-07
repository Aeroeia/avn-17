package com.aer.limit.config;

import com.aer.limit.aspect.RepeatLimitAspect;
import com.aer.limit.localCache.LocalCache;
import com.aer.lock.factory.LockFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

@Configuration
public class RepeatLimitConfig {
    @Bean
    public LocalCache localCache(){
        return new LocalCache();
    }
    @Bean
    public RepeatLimitAspect repeatLimitAspect(StringRedisTemplate redisTemplate,
                                               LocalCache localCache,
                                               LockFactory lockFactory){
        return new RepeatLimitAspect(redisTemplate,localCache,lockFactory);
    }
}
