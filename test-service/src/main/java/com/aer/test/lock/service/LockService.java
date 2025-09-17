package com.aer.test.lock.service;

import com.aer.lock.annotation.Lock;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LockService {

    @Lock(key = "#{spelTest.id}")
    public void lockTest(SpelTest spelTest) {
        log.info("Service测试");
    }

    @Data
    public static class SpelTest{
        private Long id;
    }
}
