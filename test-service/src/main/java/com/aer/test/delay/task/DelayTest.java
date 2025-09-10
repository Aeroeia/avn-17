package com.aer.test.delay.task;

import com.aer.delay.consumer.ConsumerTask;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class DelayTest implements ConsumerTask {
    @Override
    public void execute(String content) {
        log.info("消费消息:{}",content);
    }

    @Override
    public String topic() {
        return "aer";
    }
}
