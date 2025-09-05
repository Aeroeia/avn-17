package com.aer.lock.strategy;

import com.aer.common.exceptions.DaMaiFrameException;
import com.aer.lock.annotation.Lock;
import org.redisson.api.RLock;

public enum LockStrategy {
    SKIP_FAST(){
        @Override
        public boolean tryLock(RLock lock, Lock prop) throws InterruptedException {
            return lock.tryLock(0, prop.leaseTime(), prop.unit());
        }
    },
    FAIL_FAST(){
        @Override
        public boolean tryLock(RLock lock, Lock prop) throws InterruptedException {
            boolean isLock = lock.tryLock(0, prop.leaseTime(), prop.unit());
            if (!isLock) {
                throw new DaMaiFrameException("请求太频繁");
            }
            return true;
        }
    },
    KEEP_TRYING(){
        @Override
        public boolean tryLock(RLock lock, Lock prop) throws InterruptedException {
            lock.lock( prop.leaseTime(), prop.unit());
            return true;
        }
    },
    SKIP_AFTER_RETRY_TIMEOUT(){
        @Override
        public boolean tryLock(RLock lock, Lock prop) throws InterruptedException {
            return lock.tryLock(prop.waitTime(), prop.leaseTime(), prop.unit());
        }
    },
    FAIL_AFTER_RETRY_TIMEOUT(){
        @Override
        public boolean tryLock(RLock lock, Lock prop) throws InterruptedException {
            boolean isLock = lock.tryLock(prop.waitTime(), prop.leaseTime(), prop.unit());
            if (!isLock) {
                throw new DaMaiFrameException("请求太频繁");
            }
            return true;
        }
    },
    ;

    public abstract boolean tryLock(RLock rLock, Lock lock) throws InterruptedException;
}
