package com.aer.auth.controller;

import cn.hutool.core.util.RandomUtil;
import com.aer.auth.domain.dto.UserDTO;
import com.aer.auth.utils.TokenUtil;
import com.aer.common.utils.SpringUtil;
import com.alibaba.fastjson.JSON;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/user")
@Slf4j
@RequiredArgsConstructor
@Tag(name = "用户登录接口")
public class Login {
    private final StringRedisTemplate redisTemplate;
    private final String USER_LOGIN = "user_login_%s_%s";
    private final String tokenSecret = "CSYZWECHAT";
    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public String login(@RequestBody UserDTO userDto){
        log.info("login user : {}", userDto);
        String key = String.format(USER_LOGIN,1,1);
        log.info("SpringUtil:{}",SpringUtil.getPrefixDistinctionName());
        Map<String,String> map = new HashMap<>();
        map.put("userId",String.valueOf(1));
        String token = TokenUtil.createToken(RandomUtil.randomNumbers(5), JSON.toJSONString(map), 10000, tokenSecret);
        log.info("token:{}",token);
        String jsonString = JSON.toJSONString(userDto);
        log.info("jsonString:{}",jsonString);
        redisTemplate.opsForValue().set(key,jsonString,10,TimeUnit.SECONDS);
        return token;
    }
    @GetMapping("/t")
    public UserDTO t(){
        UserDTO userDTO = new UserDTO();
        userDTO.setEmail("123@qq.com");
        log.info("userDTO:{}",userDTO);
        return userDTO;
    }



}
