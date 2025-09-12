package com.aer.test.redis_stream.controller;

import com.aer.test.redis_stream.service.RedisStreamTest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/redisStream")
@RequiredArgsConstructor
@Tag(name = "测试RedisStream")
public class RedisStreamController {
    private final RedisStreamTest redisStreamTest;
    @GetMapping
    @Operation(summary = "RedisStream测试")
    public String test(){
        redisStreamTest.push();
        return "success";
    }
}
