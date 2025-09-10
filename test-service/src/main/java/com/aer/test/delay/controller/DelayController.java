package com.aer.test.delay.controller;

import com.aer.test.delay.service.DelayService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/delay")
@Tag(name = "延迟队列测试接口")
public class DelayController {
    private final DelayService delayService;
    @GetMapping
    @Operation(summary = "测试延迟队列")
    public String test(){
        log.info("开始测试延迟队列");
        delayService.send();
        return "success";
    }
}
