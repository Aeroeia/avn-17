package com.aer.user.composite.impl;


import com.aer.user.composite.AbstractUserRegisterCheckHandler;
import com.aer.user.domain.dto.UserRegisterDto;
import com.aer.user.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @program: 极度真实还原大麦网高并发实战项目。 添加 阿星不是程序员 微信，添加时备注 大麦 来获取项目的完整资料
 * @description: 用户检查
 * @author: 阿星不是程序员
 **/
@Slf4j
@Component
public class UserExistCheckHandler extends AbstractUserRegisterCheckHandler {

    @Autowired
    private UserService userService;

    @Override
    public void execute(final UserRegisterDto userRegisterDto) {
        log.info("校验树第二层-2:检查用户是否已存在");
        userService.doExist(userRegisterDto.getMobile());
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
        return 2;
    }
}
