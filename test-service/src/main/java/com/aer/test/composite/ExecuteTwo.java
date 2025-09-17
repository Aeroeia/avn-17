package com.aer.test.composite;

import composite.AbstractComposite;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ExecuteTwo extends AbstractComposite<String> {
    @Override
    protected void execute(String param) {
        log.info(param+"执行第二个任务");
    }

    @Override
    public String type() {
        return "test";
    }

    @Override
    public Integer executeParentOrder() {
        return 1;
    }

    @Override
    public Integer executeTier() {
        return 2;
    }

    @Override
    public Integer executeOrder() {
        return 1;
    }
}

