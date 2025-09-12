package com.aer.stream;

import com.aer.stream.config.RedisStreamConfigProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.stream.ObjectRecord;
import org.springframework.data.redis.connection.stream.RecordId;
import org.springframework.data.redis.connection.stream.StreamRecords;
import org.springframework.data.redis.core.StringRedisTemplate;

@RequiredArgsConstructor
@Slf4j
public class RedisStreamPush {
    private final StringRedisTemplate redisTemplate;

    private final RedisStreamConfigProperties redisStreamConfigProperties;

    public RecordId push(String msg){
        ObjectRecord<String, String> record = StreamRecords.newRecord()
                .in(redisStreamConfigProperties.getStreamName())
                .ofObject(msg)
                .withId(RecordId.autoGenerate());
        RecordId add = redisTemplate.opsForStream().add(record);
        log.info("add stream id:{}",add);
        return add;
    }
}
