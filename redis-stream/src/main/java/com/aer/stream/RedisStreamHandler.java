package com.aer.stream;

import com.aer.common.exceptions.DaMaiFrameException;
import com.alibaba.fastjson.JSON;
import io.swagger.v3.core.util.Json;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.stream.RecordId;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
@Slf4j
public class RedisStreamHandler {
    private final RedisStreamPush redisStreamPush;
    private final StringRedisTemplate redisTemplate;

    public void addGroup(String key,String groupName){
        log.info("addGroup key:{},groupName:{}",key,groupName);
        redisTemplate.opsForStream().createGroup(key,groupName);
    }
    public void delMsg(String key, RecordId id){
        log.info("del key:{},id:{}",key,id);
        redisTemplate.opsForStream().delete(key,id);
    }
    public boolean hasKey(String key){
        Optional.ofNullable(key).orElseThrow(DaMaiFrameException::new);
        return redisTemplate.hasKey(key);
    }
    //Redis Stream 必须有至少一条消息才能创建消费者组
    //
    //所以先写一条消息，然后创建组，再删除消息
    public void bindingGroup(String key,String groupName){
        if(!hasKey(key)){
            Map<String,String> map = new HashMap<>(2);
            map.put("msg","first");
            RecordId id = redisStreamPush.push(JSON.toJSONString(map));
            addGroup(key,groupName);
            delMsg(key,id);
            log.info("bindingGroup key:{},groupName:{}",key,groupName);
        }
    }
}
