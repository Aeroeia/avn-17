package com.aer.lock.factory;

import com.aer.lock.type.LockType;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class LockFactory {
    private final Map<LockType, Function<String,RLock>> lockMap;

    public LockFactory(RedissonClient redissonClient) {
        lockMap = new HashMap<>();
        lockMap.put(LockType.Reentrant,redissonClient::getLock);
        lockMap.put(LockType.Fair,redissonClient::getFairLock);
        lockMap.put(LockType.Read,name->redissonClient.getReadWriteLock(name).readLock());
        lockMap.put(LockType.Write,name->redissonClient.getReadWriteLock(name).writeLock());
    }
    public RLock getLock(LockType lockType, String name) {
        return lockMap.get(lockType).apply(name);
    }
}
