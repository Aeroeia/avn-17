package com.aer.test.redis_stream.service;

import com.aer.stream.RedisStreamPush;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RedisStreamTest {
    private final RedisStreamPush redisStreamPush;
    public void push(){
        log.info("开始测试RedisStream");
        redisStreamPush.push("测试RedisStream");
    }
}
