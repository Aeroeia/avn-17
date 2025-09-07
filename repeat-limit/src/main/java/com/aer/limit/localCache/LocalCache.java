package com.aer.limit.localCache;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class LocalCache {
    //缓存时间
    Integer durationTime = 24;

    //缓存
    Cache<String, ReentrantLock> cache;

    public LocalCache(){
        this.cache = Caffeine.newBuilder()
                .expireAfterWrite(durationTime, TimeUnit.HOURS)
                .build();
    }
    public ReentrantLock get(String key,boolean fair){
        return cache.get(key, k ->new ReentrantLock(fair));
    }
}
