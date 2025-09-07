package com.aer.limit.aspect;

import com.aer.common.exceptions.DaMaiFrameException;
import com.aer.limit.annotation.RepeatLimit;
import com.aer.limit.localCache.LocalCache;
import com.aer.lock.factory.LockFactory;
import com.aer.lock.type.LockType;
import com.aer.lock.utils.SPELUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.redisson.api.RLock;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

@Aspect
@Slf4j
@RequiredArgsConstructor
public class RepeatLimitAspect {
    private final StringRedisTemplate redisTemplate;
    private final LocalCache localCache;
    private final LockFactory lockFactory;

    @Around("@annotation(repeatLimit)")
    public Object around(ProceedingJoinPoint point, RepeatLimit repeatLimit) throws Throwable {
        log.info("进入幂等限流切面");
        String key = SPELUtil.getLockName(repeatLimit.key(), point);
        String rkey = "aer"+key;
        // 查看是否有幂等标识限流
        String flag = redisTemplate.opsForValue().get(rkey);
        if (flag != null && flag.equals("flag")) {
            throw new DaMaiFrameException(repeatLimit.message());
        }
        // 本地加锁 单实例处理同一请求 更高效
        ReentrantLock reentrantLock = localCache.get(key, true);
        boolean localLocked = false;
        try {
            localLocked = reentrantLock.tryLock();
            if (!localLocked) {
                throw new DaMaiFrameException("触发本地锁");
            }

            // 分布式锁 处理多实例
            RLock lock = lockFactory.getLock(LockType.Reentrant, key);
            boolean distributedLocked = false;
            try {
                distributedLocked = lock.tryLock(0, TimeUnit.SECONDS);
                if (!distributedLocked) {
                    throw new DaMaiFrameException("触发分布式锁");
                }

                // 二次检查是否有标识
                flag = redisTemplate.opsForValue().get(rkey);
                if (flag != null && flag.equals("flag")) {
                    throw new DaMaiFrameException(repeatLimit.message());
                }

                Object proceed = point.proceed();
                if (repeatLimit.durationTime() > 0) {
                    redisTemplate.opsForValue().set(rkey, "flag", repeatLimit.durationTime(), TimeUnit.SECONDS);
                }
                return proceed;

            } finally {
                if (distributedLocked) {
                    lock.unlock();
                }
            }
        } finally {
            if (localLocked) {
                reentrantLock.unlock();
            }
        }
    }
}
