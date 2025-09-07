package com.aer.test.controller;

import com.aer.test.service.TestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
@Tag(name = "测试接口")
public class TestController {
    private final TestService testService;
    @GetMapping("/1")
    @Operation(summary = "测试lock、SPEL")
    public String test() {
        TestService.SpelTest spelTest = new TestService.SpelTest();
        spelTest.setId(1L);
        testService.lockTest(spelTest);
        return "test";
    }
    @GetMapping("/2")
    @Operation(summary = "测试幂等")
    public String test2(){
        TestService.LimitTest limitTest = new TestService.LimitTest();
        limitTest.setName("aer");
        testService.limitTest(limitTest);
        return "success";
    }
}
