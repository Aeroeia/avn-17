package com.aer.test.delay.service;

import com.aer.delay.context.DelayQueueContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
@RequiredArgsConstructor
public class DelayService {
    private final DelayQueueContext delayQueueContext;
    public void send() {
        String msg = "延迟队列测试成功";
        delayQueueContext.sendMessage("aer",msg,30, TimeUnit.SECONDS);
        log.info("发送消息成功");
    }
}
