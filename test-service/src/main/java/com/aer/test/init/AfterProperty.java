package com.aer.test.init;

import base.AbstractApplicationInitializingBeanHandler;
import base.InitializeHandler;
import constants.InitializeHandlerType;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class AfterProperty extends AbstractApplicationInitializingBeanHandler {
    @Override
    public Integer executeOrder() {
        return 0;
    }

    @Override
    public void executeInit(ConfigurableApplicationContext context) {
        System.out.println("测试类AfterProperties执行");
    }
}
