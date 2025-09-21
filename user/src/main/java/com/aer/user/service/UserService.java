package com.aer.user.service;

import baidu.UidGenerator;
import com.aer.bloom.handler.BloomFilterHandler;
import com.aer.common.exceptions.DaMaiFrameException;
import com.aer.lock.annotation.Lock;
import com.aer.lock.type.LockType;
import com.aer.user.domain.dto.UserRegisterDto;
import com.aer.user.domain.po.User;
import com.aer.user.domain.po.UserMobile;
import com.aer.user.mapper.UserMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import composite.CompositeContainer;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService extends ServiceImpl<UserMapper, User> {
    private final CompositeContainer compositeContainer;

    private final BloomFilterHandler bloomFilterHandler;

    private final UidGenerator uidGenerator;

    private final UserMobileService userMobileService;
    @Lock(key = "register:mobile:123456789",lockType = LockType.Write)
    @Transactional
    public void register() {
        String mobile = "123456789";
        compositeContainer.execute("user_register_check", new UserRegisterDto().setMobile(mobile));
        log.info("校验树校验通过，进行用户注册");
        long userId = uidGenerator.getUid();
        Date from = Date.from(LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant());
        User user = new User()
                .setAddress("A1大道")
                .setMobile(mobile)
                .setId(userId)
                .setGender(1)
                .setName("zhangsan")
                .setRelName("张三")
                .setPassword("123456");

        this.save(user);
        //添加到mobile表
        UserMobile userMobile = new UserMobile()
                .setMobile(mobile)
                .setUserId(userId)
                .setId(uidGenerator.getUid());

        userMobileService.save(userMobile);
        bloomFilterHandler.add(mobile);

    }

    public void doExist(@NotBlank String mobile) {
        if (bloomFilterHandler.contains(mobile)) {
            log.info("手机号疑似存在,查询数据库");
            UserMobile one = userMobileService.lambdaQuery().eq(UserMobile::getMobile, mobile).one();
            log.info("查询手机号:{}",one);
            if (one != null) {
                throw new DaMaiFrameException("手机号已被注册");
            }
        }
    }

    public UserMobile getByMobile(String mobile) {
        UserMobile userMobile = userMobileService.lambdaQuery().eq(UserMobile::getMobile, mobile)
                .one();
        if(userMobile==null){
            throw new DaMaiFrameException("手机号不存在");
        }
        return userMobile;
    }
}
