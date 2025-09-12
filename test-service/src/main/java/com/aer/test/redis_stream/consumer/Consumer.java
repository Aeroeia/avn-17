package com.aer.test.redis_stream.consumer;

import com.aer.stream.MessageConsumer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.stream.ObjectRecord;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class Consumer implements MessageConsumer {
    @Override
    public void accept(ObjectRecord<String, String> message) {
        log.info("接收到消息：{}",message.getValue());
    }
}
