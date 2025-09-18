package com.aer.user.tool;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/**
 * @program: 极度真实还原大麦网高并发实战项目。 添加 阿星不是程序员 微信，添加时备注 大麦 来获取项目的完整资料 
 * @description: 计数器
 * @author: 阿星不是程序员
 **/
@Slf4j
@Component
public class RequestCounter {
    
    private final AtomicInteger count = new AtomicInteger(0);
    private final AtomicLong lastResetTime = new AtomicLong(System.currentTimeMillis());
    @Value("${request_count_threshold:1000}")
    private int maxRequestsPerSecond = 1000;
    
    private volatile boolean limitActive = false;
    private final AtomicLong limitStartTime = new AtomicLong(0);
    private static final long LIMIT_DURATION = 1000; // 限制持续时间(毫秒)
    
    public synchronized boolean onRequest() {
        long currentTime = System.currentTimeMillis();
        
        // 检查是否在限制期内
        if (limitActive && (currentTime - limitStartTime.get()) < LIMIT_DURATION) {
            log.warn("请求被限流，每秒{}次限制生效", maxRequestsPerSecond);
            return true;
        }
        
        // 限制期结束，重置状态
        if (limitActive && (currentTime - limitStartTime.get()) >= LIMIT_DURATION) {
            limitActive = false;
            count.set(0);
            lastResetTime.set(currentTime);
        }
        
        // 检查是否需要重置计数器
        if (currentTime - lastResetTime.get() >= 1000) {
            count.set(0);
            lastResetTime.set(currentTime);
        }
        
        // 增加计数器并检查是否超过阈值
        if (count.incrementAndGet() > maxRequestsPerSecond) {
            log.warn("请求超过每秒{}次限制，开始限流", maxRequestsPerSecond);
            limitActive = true;
            limitStartTime.set(currentTime);
            return true;
        }
        
        return false;
    }
}