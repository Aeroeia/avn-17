package com.aer.test.lock.controller;

import com.aer.test.lock.service.LockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/lock")
@RequiredArgsConstructor
@Tag(name = "测试接口")
public class LockController {
    private final LockService testService;

    @GetMapping("/1")
    @Operation(summary = "测试lock、SPEL")
    public String test() {
        LockService.SpelTest spelTest = new LockService.SpelTest();
        spelTest.setId(1L);
        testService.lockTest(spelTest);
        return "test";
    }

}
