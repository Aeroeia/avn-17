package com.aer.test.bloomFilter;

import com.aer.bloom.handler.BloomFilterHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("bloom")
@Tag(name = "布隆过滤器")
@RequiredArgsConstructor
public class BloomFilterController {
    private final BloomFilterHandler bloomFilterHandler;
    @GetMapping
    @Operation(summary = "布隆过滤器")
    public String bloom() {
        bloomFilterHandler.add("bloom");
        boolean contains = bloomFilterHandler.contains("bloom");
        if(contains){
            log.info("布隆过滤器contains");
        }
        else{
            log.info("布隆过滤器not contains");
        }
        System.out.println("元素个数"+bloomFilterHandler.count());
        System.out.println("位数组大小"+bloomFilterHandler.getSize());
        return "success";
    }
}
