package com.aer.test.limit.controller;

import com.aer.test.limit.service.LimitService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/limit")
@RequiredArgsConstructor
@Tag(name = "测试接口")
public class LimitController {
    private final LimitService limitService;

    @GetMapping("/2")
    @Operation(summary = "测试幂等")
    public String test2(){
        LimitService.LimitTest limitTest = new LimitService.LimitTest();
        limitTest.setName("aer");
        limitService.limitTest(limitTest);
        return "success";
    }

}
