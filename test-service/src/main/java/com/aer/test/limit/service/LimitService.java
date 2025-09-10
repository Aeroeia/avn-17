package com.aer.test.limit.service;

import com.aer.limit.annotation.RepeatLimit;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LimitService {


    @RepeatLimit(key = "repeatlimit:#{limitTest.name}",durationTime = 120)
    public void limitTest(LimitTest limitTest) {
        log.info("Limit测试");
    }

    @Data
    public static class LimitTest{
        private String name;
    }
}
