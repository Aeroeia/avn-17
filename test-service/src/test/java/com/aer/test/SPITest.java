package com.aer.test;

import com.aer.captcha.service.CaptchaService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ServiceLoader;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SPITest {
    @Test
    public void test(){
        for (CaptchaService captchaService : ServiceLoader.load(CaptchaService.class)) {
            System.out.println(captchaService.captchaType());
        }

    }
}