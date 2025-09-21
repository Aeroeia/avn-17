package com.aer.user.controller;

import com.aer.user.domain.po.UserMobile;
import com.aer.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "用户接口")
public class UserController {
    private final UserService userService;
    @GetMapping("/register")
    @Operation(summary = "用户注册")
    public String register()
    {
        userService.register();
        return "注册成功";
    }
    @GetMapping("/get")
    public UserMobile get(){
        String mobile = "123456789";
        return userService.getByMobile(mobile);
    }
}
