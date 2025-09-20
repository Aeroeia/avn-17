package com.aer.user.composite.impl;


import com.aer.captcha.handler.CaptchaHandle;
import com.aer.captcha.model.common.ResponseModel;
import com.aer.captcha.model.vo.CaptchaVO;
import com.aer.common.enums.BaseCode;
import com.aer.common.exceptions.DaMaiFrameException;
import com.aer.common.utils.StringUtil;
import com.aer.user.composite.AbstractUserRegisterCheckHandler;
import com.aer.user.domain.dto.UserRegisterDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

/**
 * @program: 极度真实还原大麦网高并发实战项目。 添加 阿星不是程序员 微信，添加时备注 大麦 来获取项目的完整资料 
 * @description: 用户注册检查
 * @author: 阿星不是程序员
 **/
@Slf4j
@Component
public class UserRegisterVerifyCaptcha extends AbstractUserRegisterCheckHandler {
    
    @Autowired
    private CaptchaHandle captchaHandle;
    
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    protected void execute(UserRegisterDto param) {
        log.info("校验树第一层，比对确认密码和验证码二次校验");
    }

    //    @Override
//    protected void execute(UserRegisterDto param) {
//        String password = param.getPassword();
//        String confirmPassword = param.getConfirmPassword();
//        if (!password.equals(confirmPassword)) {
//            throw new DaMaiFrameException(BaseCode.TWO_PASSWORDS_DIFFERENT);
//        }
//        String verifyCaptcha = redisTemplate.opsForValue().get("verify_captcha_id"+param.getCaptchaId());
//        if (StringUtil.isEmpty(verifyCaptcha)) {
//            throw new DaMaiFrameException(BaseCode.VERIFY_CAPTCHA_ID_NOT_EXIST);
//        }
//        if ("yes".equals(verifyCaptcha)) {
//            if (StringUtil.isEmpty(param.getCaptchaVerification())) {
//                throw new DaMaiFrameException(BaseCode.VERIFY_CAPTCHA_EMPTY);
//            }
//            log.info("传入的captchaVerification:{}",param.getCaptchaVerification());
//            CaptchaVO captchaVO = new CaptchaVO();
//            captchaVO.setCaptchaVerification(param.getCaptchaVerification());
//            ResponseModel responseModel = captchaHandle.verification(captchaVO);
//            if (!responseModel.isSuccess()) {
//                throw new DaMaiFrameException(responseModel.getRepCode(),responseModel.getRepMsg());
//            }
//        }
//    }
//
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
