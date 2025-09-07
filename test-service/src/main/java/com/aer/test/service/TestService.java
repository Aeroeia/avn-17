package com.aer.test.service;

import com.aer.limit.annotation.RepeatLimit;
import com.aer.lock.annotation.Lock;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TestService {


    @Lock(key = "#{spelTest.id}")
    public void lockTest(SpelTest spelTest) {
        log.info("Service测试");
    }

    @RepeatLimit(key = "repeatlimit:#{limitTest.name}",durationTime = 120)
    public void limitTest(LimitTest limitTest) {
        log.info("Limit测试");
    }

    @Data
    public static class SpelTest{
        private Long id;
    }
    @Data
    public static class LimitTest{
        private String name;
    }
}
