package com.aer.test.init;

import base.AbstractApplicationStartEventListenerHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ApplicationStart extends AbstractApplicationStartEventListenerHandler {

    @Override
    public Integer executeOrder() {
        return 0;
    }

    @Override
    public void executeInit(ConfigurableApplicationContext context) {
        System.out.println("测试类中ApplicationStart初始化执行");
    }
}
