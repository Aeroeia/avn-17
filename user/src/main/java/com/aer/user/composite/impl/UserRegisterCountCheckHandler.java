package com.aer.user.composite.impl;

import com.aer.common.enums.BaseCode;
import com.aer.common.exceptions.DaMaiFrameException;
import com.aer.user.composite.AbstractUserRegisterCheckHandler;
import com.aer.user.domain.dto.UserRegisterDto;
import com.aer.user.tool.RequestCounter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @program: 极度真实还原大麦网高并发实战项目。 添加 阿星不是程序员 微信，添加时备注 大麦 来获取项目的完整资料 
 * @description: 用户注册请求数检查
 * @author: 阿星不是程序员
 **/
@Component
@Slf4j
public class UserRegisterCountCheckHandler extends AbstractUserRegisterCheckHandler {
    
    @Autowired
    private RequestCounter requestCounter;
    
    @Override
    protected void execute(final UserRegisterDto param) {
        log.info("校验树第二层-1：单机限流");
        boolean result = requestCounter.onRequest();
        if (result) {
            throw new DaMaiFrameException(BaseCode.USER_REGISTER_FREQUENCY);
        }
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
