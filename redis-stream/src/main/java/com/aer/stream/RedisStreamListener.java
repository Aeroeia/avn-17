package com.aer.stream;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.stream.ObjectRecord;
import org.springframework.data.redis.stream.StreamListener;

@Slf4j
@RequiredArgsConstructor
public class RedisStreamListener implements StreamListener<String, ObjectRecord<String,String>> {
    private final MessageConsumer messageConsumer;
    @Override
    public void onMessage(ObjectRecord<String, String> message) {
        messageConsumer.accept(message);
    }
}
