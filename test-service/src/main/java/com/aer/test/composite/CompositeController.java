package com.aer.test.composite;

import composite.CompositeContainer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/composite")
@Tag(name = "组件接口")
public class CompositeController {
    private final CompositeContainer<String> compositeContainer;
    @GetMapping
    @Operation(summary = "组件测试")
    public String compositeTest(){
        compositeContainer.execute("test","test");
        return "success";
    }
}
