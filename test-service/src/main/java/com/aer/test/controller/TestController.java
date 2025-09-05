package com.aer.test.controller;

import com.aer.test.service.TestService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
@Tag(name = "测试接口")
public class TestController {
    private final TestService testService;
    @GetMapping
    public String test() {
        TestService.SpelTest spelTest = new TestService.SpelTest();
        spelTest.setId(1L);
        testService.lockTest(spelTest);
        return "test";
    }
}
