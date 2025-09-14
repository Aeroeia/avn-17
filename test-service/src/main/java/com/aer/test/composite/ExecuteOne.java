package com.aer.test.composite;

import composite.AbstractComposite;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ExecuteOne extends AbstractComposite<String> {
    @Override
    protected void execute(String param) {
        log.info(param+"执行第一个任务");
    }

    @Override
    public String type() {
        return "test";
    }

    @Override
    public Integer executeParentOrder() {
        return 0;
    }

    @Override
    public Integer executeTier() {
        return 1;
    }

    @Override
    public Integer executeOrder() {
        return 1;
    }
}
