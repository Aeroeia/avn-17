package com.aer.lock.aspect;

import com.aer.lock.annotation.Lock;
import com.aer.lock.factory.LockFactory;
import com.aer.lock.strategy.LockStrategy;
import com.aer.lock.utils.SpELUtil;
import com.aer.lock.utils.Spel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.redisson.api.RLock;
import org.springframework.core.annotation.Order;

@Aspect
@Slf4j
@Order(-10)
@RequiredArgsConstructor
public class LockAspect {
    private final LockFactory lockFactory;
    @Around("@annotation(lock)")
    public Object around(ProceedingJoinPoint point, Lock lock) throws Throwable {
        log.info("LockAspect around");
        String key = Spel.getLockName(lock.key(),point);
        log.info("LockAspect around key:{}",key);
        RLock rLock = lockFactory.getLock(lock.lockType(), key);
        boolean flag = lock.lockStrategy().tryLock(rLock, lock);
        log.info("LockAspect around flag:{}",flag);
        if(!flag){
            return null;
        }
        try {
            return point.proceed();
        }
        finally {
            rLock.unlock();
        }
    }
}
